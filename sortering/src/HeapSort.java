import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class HeapSort {

    private final boolean vis;
    private int sammenligninger = 0;
    private int ombytninger = 0;

    public HeapSort(boolean vis) {
        this.vis = vis;
    }

    public int getSammenligninger() {
        return sammenligninger;
    }

    public int getOmbytninger() {
        return ombytninger;
    }

    public void sorter(List<Sted> steder) {
        int antal = steder.size();

        for (int i = antal / 2 - 1; i >= 0; i--) {
            synk(steder, i, antal);
        }

        if (vis) {
            System.out.println("Heapen er bygget. Det største tal står øverst:");
            tegnTræ(steder, antal);
        }

        for (int slut = antal - 1; slut > 0; slut--) {
            byt(steder, 0, slut);
            synk(steder, 0, slut);

            if (vis) {
                System.out.println("Byttede toppen med plads " + slut + ". " + steder.get(slut).getMeter()
                        + " står nu på sin endelige plads. Heapen har nu " + slut + " elementer:");
                tegnTræ(steder, slut);
            }
        }
    }

    private void synk(List<Sted> steder, int forælder, int heapStørrelse) {
        while (true) {
            int venstre = 2 * forælder + 1;
            int højre = 2 * forælder + 2;
            int størst = forælder;

            if (venstre < heapStørrelse) {
                sammenligninger++;
                if (steder.get(venstre).getMeter() > steder.get(størst).getMeter()) {
                    størst = venstre;
                }
            }
            if (højre < heapStørrelse) {
                sammenligninger++;
                if (steder.get(højre).getMeter() > steder.get(størst).getMeter()) {
                    størst = højre;
                }
            }

            if (størst == forælder) {
                return;
            }

            byt(steder, forælder, størst);
            forælder = størst;
        }
    }

    private void byt(List<Sted> steder, int a, int b) {
        if (a != b) {
            Collections.swap(steder, a, b);
            ombytninger++;
        }
    }

    private void tegnTræ(List<Sted> steder, int heapStørrelse) {
        int bredde = 8;
        int niveauer = 1;
        while ((1 << niveauer) - 1 < heapStørrelse) {
            niveauer++;
        }

        int plads = 0;
        for (int niveau = 0; niveau < niveauer; niveau++) {
            int antalPåNiveau = 1 << niveau;
            int skridt = (1 << (niveauer - 1 - niveau)) - 1;
            StringBuilder linje = new StringBuilder(" ".repeat(skridt * bredde / 2));
            for (int k = 0; k < antalPåNiveau && plads < heapStørrelse; k++) {
                String tekst = "" + steder.get(plads).getMeter();
                int venstrePad = (bredde - tekst.length()) / 2;
                String celle = " ".repeat(venstrePad) + tekst;
                linje.append(String.format("%-" + bredde + "s", celle));
                linje.append(" ".repeat(skridt * bredde));
                plads++;
            }
            System.out.println(linje.toString().stripTrailing());
        }

        StringBuilder færdige = new StringBuilder();
        for (int k = heapStørrelse; k < steder.size(); k++) {
            færdige.append(steder.get(k).getMeter()).append(" ");
        }
        if (færdige.length() > 0) {
            System.out.println("Færdige (sorteret bagerst): " + færdige.toString().stripTrailing());
        }
        System.out.println();
    }

    static void kør(String navn, List<Sted> steder, boolean visTrin) {
        System.out.println("--- " + navn + " ---");
        List<Sted> kopi = new ArrayList<>(steder);
        HeapSort heapSort = new HeapSort(visTrin);
        heapSort.sorter(kopi);
        System.out.println("Resultat:");
        for (Sted sted : kopi) {
            System.out.println("  " + sted);
        }
        System.out.println("Sammenligninger: " + heapSort.getSammenligninger() + ", ombytninger: " + heapSort.getOmbytninger());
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

    static void størreData(int antal) {
        System.out.println("Større data: " + antal + " steder");
        System.out.printf("%-12s %-18s %-14s%n", "Data", "Sammenligninger", "Ombytninger");
        for (String slags : new String[]{"tilfældig", "sorteret", "omvendt"}) {
            HeapSort heapSort = new HeapSort(false);
            heapSort.sorter(stortSæt(antal, slags));
            System.out.printf("%-12s %-18d %-14d%n", slags, heapSort.getSammenligninger(), heapSort.getOmbytninger());
        }
        System.out.println();
    }

    static void visUstabilitet() {
        System.out.println("Er Heap Sort stabil? Tre steder med samme afstand");
        List<Sted> steder = new ArrayList<>();
        steder.add(new Sted("A", 100));
        steder.add(new Sted("B", 100));
        steder.add(new Sted("C", 100));
        System.out.println("Før:   " + steder);

        new HeapSort(false).sorter(steder);
        System.out.println("Efter: " + steder);
        System.out.println("A, B og C havde alle samme afstand, men rækkefølgen er blevet ændret. Heap Sort er ikke stabil.");
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Heap Sort ===");
        System.out.println();
        kør("Tilfældig rækkefølge", Data.tilfældig(), true);
        kør("Allerede sorteret", Data.sorteret(), false);
        kør("Omvendt rækkefølge", Data.omvendt(), false);

        System.out.println("=== Større data ===");
        System.out.println();
        størreData(1000);
        størreData(2000);

        System.out.println("=== Stabilitet ===");
        System.out.println();
        visUstabilitet();
    }
}
