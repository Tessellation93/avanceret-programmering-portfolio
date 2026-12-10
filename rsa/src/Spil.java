import java.util.List;

public class Spil {

    public static final String HEMMELIG_BESKED = "ADGANGSKODE: ESCAPE42";
    public static final String ADGANGSKODE = "ESCAPE42";

    public static String tjekPrimtal(long p, long q) {
        if (!Rsa.erPrimtal(p)) {
            return p + " er ikke et primtal.";
        }
        if (!Rsa.erPrimtal(q)) {
            return q + " er ikke et primtal.";
        }
        if (p == q) {
            return "p og q skal være to forskellige primtal.";
        }
        return null;
    }

    public static String tjekE(long e, long phi) {
        if (e <= 1 || e >= phi) {
            return "e skal være større end 1 og mindre end φ(n) = " + phi + ".";
        }
        long fælles = Rsa.gcd(e, phi);
        if (fælles != 1) {
            return "e og φ(n) har den fælles divisor " + fælles + ", så e kan ikke bruges.";
        }
        return null;
    }

    public static String tjekD(long d, long e, long phi) {
        long rest = (e * d) % phi;
        if (rest != 1) {
            return "(e × d) mod φ(n) giver " + rest + ", men det skal give 1.";
        }
        return null;
    }

    public static List<Long> krypteretBesked(long e, long n) {
        return Rsa.krypterTekst(HEMMELIG_BESKED, e, n);
    }

    public static String dekrypteretBesked(long d, long e, long n) {
        return Rsa.dekrypterTekst(krypteretBesked(e, n), d, n);
    }

    public static boolean tjekAdgangskode(String kode) {
        return kode != null && kode.trim().equalsIgnoreCase(ADGANGSKODE);
    }
}
