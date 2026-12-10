import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Server {

    static final int PORT = 8080;

    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("localhost", PORT), 0);
        server.createContext("/", Server::håndter);
        server.start();
        System.out.println("RSA Escape Room kører på http://localhost:" + PORT);
        System.out.println("Tryk Ctrl+C for at stoppe.");
    }

    static void håndter(HttpExchange udveksling) throws IOException {
        String sti = udveksling.getRequestURI().getPath();
        try {
            if (sti.equals("/")) {
                byte[] side = Files.readAllBytes(Path.of("..", "web", "index.html"));
                send(udveksling, 200, "text/html; charset=utf-8", side);
            } else if (sti.startsWith("/api/")) {
                String svar = api(sti, læsParametre(udveksling));
                send(udveksling, 200, "application/json; charset=utf-8", svar.getBytes(StandardCharsets.UTF_8));
            } else {
                send(udveksling, 404, "text/plain; charset=utf-8", "Ikke fundet".getBytes(StandardCharsets.UTF_8));
            }
        } catch (RuntimeException fejl) {
            String svar = resultat("Ugyldigt input.");
            send(udveksling, 200, "application/json; charset=utf-8", svar.getBytes(StandardCharsets.UTF_8));
        }
    }

    static String api(String sti, Map<String, String> parametre) {
        switch (sti) {
            case "/api/niveau1":
                return resultat(Spil.tjekPrimtal(tal(parametre, "p"), tal(parametre, "q")));
            case "/api/niveau2": {
                long p = tal(parametre, "p");
                long q = tal(parametre, "q");
                String fejl = Spil.tjekPrimtal(p, q);
                if (fejl == null) {
                    fejl = Spil.tjekE(tal(parametre, "e"), Rsa.beregnPhi(p, q));
                }
                if (fejl != null) {
                    return resultat(fejl);
                }
                return "{\"ok\":true,\"n\":" + Rsa.beregnN(p, q) + ",\"phi\":" + Rsa.beregnPhi(p, q) + "}";
            }
            case "/api/hint2": {
                long phi = Rsa.beregnPhi(tal(parametre, "p"), tal(parametre, "q"));
                return "{\"ok\":true,\"e\":" + Rsa.gyldigeE(phi, 5) + "}";
            }
            case "/api/niveau3": {
                long phi = Rsa.beregnPhi(tal(parametre, "p"), tal(parametre, "q"));
                return resultat(Spil.tjekD(tal(parametre, "d"), tal(parametre, "e"), phi));
            }
            case "/api/hint3": {
                long phi = Rsa.beregnPhi(tal(parametre, "p"), tal(parametre, "q"));
                return "{\"ok\":true,\"d\":" + Rsa.modInvers(tal(parametre, "e"), phi) + "}";
            }
            case "/api/niveau4/besked": {
                long n = Rsa.beregnN(tal(parametre, "p"), tal(parametre, "q"));
                List<Long> krypteret = Spil.krypteretBesked(tal(parametre, "e"), n);
                return "{\"ok\":true,\"kryptering\":" + krypteret + "}";
            }
            case "/api/niveau4/dekrypter": {
                long n = Rsa.beregnN(tal(parametre, "p"), tal(parametre, "q"));
                String tekst = Spil.dekrypteretBesked(tal(parametre, "d"), tal(parametre, "e"), n);
                return "{\"ok\":true,\"tekst\":" + jsonTekst(tekst) + "}";
            }
            case "/api/niveau5":
                if (Spil.tjekAdgangskode(parametre.get("kode"))) {
                    return resultat(null);
                }
                return resultat("Forkert adgangskode.");
            default:
                return resultat("Ukendt kald.");
        }
    }

    static long tal(Map<String, String> parametre, String navn) {
        long værdi = Long.parseLong(parametre.get(navn).trim());
        if (værdi < 0 || værdi > 1_000_000) {
            throw new IllegalArgumentException("Tallet er uden for rækkevidde");
        }
        return værdi;
    }

    static Map<String, String> læsParametre(HttpExchange udveksling) {
        Map<String, String> parametre = new HashMap<>();
        String forespørgsel = udveksling.getRequestURI().getRawQuery();
        if (forespørgsel == null) {
            return parametre;
        }
        for (String par : forespørgsel.split("&")) {
            String[] dele = par.split("=", 2);
            String nøgle = URLDecoder.decode(dele[0], StandardCharsets.UTF_8);
            String værdi = dele.length > 1 ? URLDecoder.decode(dele[1], StandardCharsets.UTF_8) : "";
            parametre.put(nøgle, værdi);
        }
        return parametre;
    }

    static String resultat(String fejl) {
        if (fejl == null) {
            return "{\"ok\":true}";
        }
        return "{\"ok\":false,\"besked\":" + jsonTekst(fejl) + "}";
    }

    static String jsonTekst(String tekst) {
        StringBuilder ud = new StringBuilder("\"");
        for (char tegn : tekst.toCharArray()) {
            if (tegn == '"' || tegn == '\\') {
                ud.append('\\').append(tegn);
            } else if (tegn < 32) {
                ud.append(String.format("\\u%04x", (int) tegn));
            } else {
                ud.append(tegn);
            }
        }
        return ud.append("\"").toString();
    }

    static void send(HttpExchange udveksling, int kode, String type, byte[] indhold) throws IOException {
        udveksling.getResponseHeaders().set("Content-Type", type);
        udveksling.sendResponseHeaders(kode, indhold.length);
        udveksling.getResponseBody().write(indhold);
        udveksling.close();
    }
}
