public class SpilTest {

    static int bestået = 0;
    static int fejlet = 0;

    static void tjek(String navn, Object forventet, Object faktisk) {
        if (java.util.Objects.equals(forventet, faktisk)) {
            bestået++;
            System.out.println("OK    " + navn);
        } else {
            fejlet++;
            System.out.println("FEJL  " + navn + ": forventet " + forventet + ", fik " + faktisk);
        }
    }

    public static void main(String[] args) {
        tjek("17 og 19 er gyldige primtal", null, Spil.tjekPrimtal(17, 19));
        tjek("16 afvises som primtal", "16 er ikke et primtal.", Spil.tjekPrimtal(16, 19));
        tjek("samme primtal to gange afvises", "p og q skal være to forskellige primtal.", Spil.tjekPrimtal(17, 17));

        tjek("e=5 er gyldig for phi=288", null, Spil.tjekE(5, 288));
        tjek("e=6 afvises (fælles divisor 6)", "e og φ(n) har den fælles divisor 6, så e kan ikke bruges.", Spil.tjekE(6, 288));
        tjek("e=1 afvises", "e skal være større end 1 og mindre end φ(n) = 288.", Spil.tjekE(1, 288));

        tjek("d=173 er rigtig for e=5 og phi=288", null, Spil.tjekD(173, 5, 288));
        tjek("d=7 afvises", "(e × d) mod φ(n) giver 35, men det skal give 1.", Spil.tjekD(7, 5, 288));

        tjek("rigtig d dekrypterer beskeden", Spil.HEMMELIG_BESKED, Spil.dekrypteretBesked(173, 5, 323));
        tjek("forkert d giver ikke beskeden", false, Spil.HEMMELIG_BESKED.equals(Spil.dekrypteretBesked(7, 5, 323)));

        tjek("rigtig adgangskode", true, Spil.tjekAdgangskode("ESCAPE42"));
        tjek("adgangskode med små bogstaver", true, Spil.tjekAdgangskode(" escape42 "));
        tjek("forkert adgangskode", false, Spil.tjekAdgangskode("andet"));

        System.out.println();
        System.out.println(bestået + " bestået, " + fejlet + " fejlet");
        if (fejlet > 0) {
            System.exit(1);
        }
    }
}
