import java.util.HashSet;
import java.util.Set;

public class Sammenlign {

    static Rum byg(int antal, boolean medRing) {
        Rum head = new Rum("0");
        Rum forrige = head;
        Rum ringensStart = null;
        for (int i = 1; i < antal; i++) {
            Rum rum = new Rum("" + i);
            forrige.setNæste(rum);
            forrige = rum;
            if (i == antal / 2) {
                ringensStart = rum;
            }
        }
        if (medRing) {
            forrige.setNæste(ringensStart);
        }
        return head;
    }

    static long brugtHukommelse() {
        System.gc();
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    static void mål(int antal, boolean medRing) {
        Rum station = byg(antal, medRing);

        FloydStille.harRing(station);
        Logbog.harRing(station);

        long start = System.nanoTime();
        boolean floyd = FloydStille.harRing(station);
        long floydTid = System.nanoTime() - start;

        start = System.nanoTime();
        boolean logbog = Logbog.harRing(station);
        long logbogTid = System.nanoTime() - start;

        long før = brugtHukommelse();
        Set<Rum> besøgte = new HashSet<>();
        Logbog.harRing(station, besøgte);
        long efter = brugtHukommelse();
        besøgte.size();

        System.out.printf("%-10d %-6s %-8s %-8s %12.2f %12.2f %10.1f%n",
                antal, medRing ? "ja" : "nej", floyd, logbog,
                floydTid / 1_000_000.0, logbogTid / 1_000_000.0,
                (efter - før) / (1024.0 * 1024.0));
    }

    public static void main(String[] args) {
        System.out.printf("%-10s %-6s %-8s %-8s %12s %12s %10s%n",
                "Rum", "Ring", "Floyd", "HashSet", "Floyd ms", "HashSet ms", "Set MB");

        int[] størrelser = {1_000, 10_000, 100_000, 1_000_000};
        for (int antal : størrelser) {
            mål(antal, true);
        }
        mål(1_000_000, false);
    }
}
