import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class QuickSort {

    private final boolean vis;
    private final boolean medianAfTre;
    private int sammenligninger = 0;
    private int ombytninger = 0;

    public QuickSort(boolean vis, boolean medianAfTre) {
        this.vis = vis;
        this.medianAfTre = medianAfTre;
    }

    public int getSammenligninger() {
        return sammenligninger;
    }

    public int getOmbytninger() {
        return ombytninger;
    }

    public void sorter(List<Sted> steder, int lav, int høj, int dybde) {
        if (lav >= høj) {
            return;
        }

        if (vis) {
            System.out.println("  ".repeat(dybde) + "deler [" + meterTekst(steder, lav, høj) + "]");
        }

        int pivotPlads = partitioner(steder, lav, høj);

        if (vis) {
            System.out.println("  ".repeat(dybde) + "pivot " + steder.get(pivotPlads).getMeter() + " står nu på plads " + pivotPlads
                    + ": [" + meterTekst(steder, lav, høj) + "]");
        }

        sorter(steder, lav, pivotPlads - 1, dybde + 1);
        sorter(steder, pivotPlads + 1, høj, dybde + 1);
    }

    private int partitioner(List<Sted> steder, int lav, int høj) {
        if (medianAfTre) {
            int midten = findMedian(steder, lav, høj);
            byt(steder, midten, høj);
        }

        Sted pivot = steder.get(høj);
        int i = lav - 1;

        for (int j = lav; j < høj; j++) {
            sammenligninger++;
            if (steder.get(j).getMeter() < pivot.getMeter()) {
                i++;
                byt(steder, i, j);
            }
        }

        byt(steder, i + 1, høj);
        return i + 1;
    }

    private int findMedian(List<Sted> steder, int lav, int høj) {
        int midten = lav + (høj - lav) / 2;
        int x = steder.get(lav).getMeter();
        int y = steder.get(midten).getMeter();
        int z = steder.get(høj).getMeter();
        sammenligninger = sammenligninger + 3;

        if ((x <= y && y <= z) || (z <= y && y <= x)) {
            return midten;
        }
        if ((y <= x && x <= z) || (z <= x && x <= y)) {
            return lav;
        }
        return høj;
    }

    private void byt(List<Sted> steder, int a, int b) {
        if (a != b) {
            Collections.swap(steder, a, b);
            ombytninger++;
        }
    }

    private String meterTekst(List<Sted> steder, int lav, int høj) {
        StringBuilder tekst = new StringBuilder();
        for (int k = lav; k <= høj; k++) {
            if (k > lav) {
                tekst.append(" ");
            }
            tekst.append(steder.get(k).getMeter());
        }
        return tekst.toString();
    }

    static void kør(String navn, List<Sted> steder, boolean visTrin) {
        System.out.println("--- " + navn + " ---");
        List<Sted> kopi = new ArrayList<>(steder);
        QuickSort quickSort = new QuickSort(visTrin, false);
        quickSort.sorter(kopi, 0, kopi.size() - 1, 0);
        System.out.println("Resultat:");
        for (Sted sted : kopi) {
            System.out.println("  " + sted);
        }
        System.out.println("Sammenligninger: " + quickSort.getSammenligninger() + ", ombytninger: " + quickSort.getOmbytninger());
        System.out.println();
    }

    static List<Sted> stortSæt(int antal, String slags) {
        List<Sted> liste = new ArrayList<>();
        Random tilfældigt = new Random(1);
        for (int i = 0; i < antal; i++) {
            int meter = i * 10;
            if (slags.equals("tilfældig")) {
                meter = tilfældigt.nextInt(100000);
            } else if (slags.equals("omvendt")) {
                meter = (antal - i) * 10;
            }
            liste.add(new Sted("Sted " + i, meter));
        }
        return liste;
    }

    static String tæl(int antal, String slags, boolean medianAfTre) {
        QuickSort quickSort = new QuickSort(false, medianAfTre);
        List<Sted> liste = stortSæt(antal, slags);
        try {
            quickSort.sorter(liste, 0, liste.size() - 1, 0);
        } catch (StackOverflowError fejl) {
            return "stack overflow";
        }
        return "" + quickSort.getSammenligninger();
    }

    static void sammenlignPivot(int antal) {
        System.out.println("Større data: " + antal + " steder, antal sammenligninger");
        System.out.printf("%-12s %-22s %-22s%n", "Data", "Sidste som pivot", "Median af tre");
        for (String slags : new String[]{"tilfældig", "sorteret", "omvendt"}) {
            System.out.printf("%-12s %-22s %-22s%n", slags, tæl(antal, slags, false), tæl(antal, slags, true));
        }
        System.out.println();
    }

    static void visUstabilitet() {
        System.out.println("Er Quick Sort stabil? Tre steder, hvor A og B har samme afstand");
        List<Sted> steder = new ArrayList<>();
        steder.add(new Sted("A", 100));
        steder.add(new Sted("B", 100));
        steder.add(new Sted("C", 200));
        System.out.println("Før:  " + steder);

        QuickSort quickSort = new QuickSort(false, false);
        quickSort.sorter(steder, 0, steder.size() - 1, 0);
        System.out.println("Efter: " + steder);
        System.out.println("A stod før B, men står nu efter B. Quick Sort er derfor ikke stabil.");
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Quick Sort, sidste element som pivot ===");
        System.out.println();
        kør("Tilfældig rækkefølge", Data.tilfældig(), true);
        kør("Allerede sorteret", Data.sorteret(), false);
        kør("Omvendt rækkefølge", Data.omvendt(), false);

        System.out.println("=== Pivotvalg ===");
        System.out.println();
        sammenlignPivot(1000);

        System.out.println("=== Stabilitet ===");
        System.out.println();
        visUstabilitet();
    }
}
