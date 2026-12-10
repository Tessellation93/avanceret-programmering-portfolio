import java.util.ArrayList;
import java.util.List;

public class Rsa {

    public static boolean erPrimtal(long tal) {
        if (tal < 2) {
            return false;
        }
        for (long i = 2; i * i <= tal; i++) {
            if (tal % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static long gcd(long a, long b) {
        while (b != 0) {
            long rest = a % b;
            a = b;
            b = rest;
        }
        return a;
    }

    public static long modPotens(long base, long eksponent, long modulus) {
        long resultat = 1;
        base = base % modulus;
        while (eksponent > 0) {
            if (eksponent % 2 == 1) {
                resultat = (resultat * base) % modulus;
            }
            base = (base * base) % modulus;
            eksponent = eksponent / 2;
        }
        return resultat;
    }

    public static long modInvers(long e, long phi) {
        for (long d = 1; d < phi; d++) {
            if ((e * d) % phi == 1) {
                return d;
            }
        }
        return -1;
    }

    public static long beregnN(long p, long q) {
        return p * q;
    }

    public static long beregnPhi(long p, long q) {
        return (p - 1) * (q - 1);
    }

    public static boolean erGyldigE(long e, long phi) {
        return e > 1 && e < phi && gcd(e, phi) == 1;
    }

    public static List<Long> gyldigeE(long phi, int antal) {
        List<Long> liste = new ArrayList<>();
        for (long e = 2; e < phi && liste.size() < antal; e++) {
            if (erGyldigE(e, phi)) {
                liste.add(e);
            }
        }
        return liste;
    }

    public static long krypter(long besked, long e, long n) {
        return modPotens(besked, e, n);
    }

    public static long dekrypter(long kryptering, long d, long n) {
        return modPotens(kryptering, d, n);
    }

    public static List<Long> krypterTekst(String tekst, long e, long n) {
        List<Long> resultat = new ArrayList<>();
        for (char tegn : tekst.toCharArray()) {
            resultat.add(krypter(tegn, e, n));
        }
        return resultat;
    }

    public static String dekrypterTekst(List<Long> krypteret, long d, long n) {
        StringBuilder tekst = new StringBuilder();
        for (long tal : krypteret) {
            tekst.append((char) dekrypter(tal, d, n));
        }
        return tekst.toString();
    }
}
