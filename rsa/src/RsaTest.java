import java.util.List;

public class RsaTest {

    static int bestået = 0;
    static int fejlet = 0;

    static void tjek(String navn, Object forventet, Object faktisk) {
        if (forventet.equals(faktisk)) {
            bestået++;
            System.out.println("OK    " + navn);
        } else {
            fejlet++;
            System.out.println("FEJL  " + navn + ": forventet " + forventet + ", fik " + faktisk);
        }
    }

    public static void main(String[] args) {
        tjek("1 er ikke et primtal", false, Rsa.erPrimtal(1));
        tjek("2 er et primtal", true, Rsa.erPrimtal(2));
        tjek("17 er et primtal", true, Rsa.erPrimtal(17));
        tjek("91 er ikke et primtal (7 x 13)", false, Rsa.erPrimtal(91));

        tjek("gcd(12, 18) er 6", 6L, Rsa.gcd(12, 18));
        tjek("gcd(17, 3120) er 1", 1L, Rsa.gcd(17, 3120));

        tjek("3^5 mod 7 er 5", 5L, Rsa.modPotens(3, 5, 7));
        tjek("4^13 mod 497 er 445", 445L, Rsa.modPotens(4, 13, 497));

        tjek("e=3 phi=20 giver d=7", 7L, Rsa.modInvers(3, 20));
        tjek("e=17 phi=3120 giver d=2753", 2753L, Rsa.modInvers(17, 3120));

        tjek("n af 61 og 53", 3233L, Rsa.beregnN(61, 53));
        tjek("phi af 61 og 53", 3120L, Rsa.beregnPhi(61, 53));
        tjek("e=17 er gyldig for phi=3120", true, Rsa.erGyldigE(17, 3120));
        tjek("e=15 er ikke gyldig for phi=3120", false, Rsa.erGyldigE(15, 3120));

        tjek("kryptering af 65", 2790L, Rsa.krypter(65, 17, 3233));
        tjek("dekryptering af 2790", 65L, Rsa.dekrypter(2790, 2753, 3233));

        List<Long> krypteret = Rsa.krypterTekst("HEJ", 17, 3233);
        tjek("tekst kan dekrypteres igen", "HEJ", Rsa.dekrypterTekst(krypteret, 2753, 3233));

        System.out.println();
        System.out.println(bestået + " bestået, " + fejlet + " fejlet");
        if (fejlet > 0) {
            System.exit(1);
        }
    }
}
