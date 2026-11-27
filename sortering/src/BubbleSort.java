import java.util.*;

public class BubbleSort {

    static int sammenligninger;
    static int ombytninger;
    static boolean vis;

    static void sorter(List<Sted> steder) {
        int n = steder.size();
        for (int i = 0; i < n - 1; i++) {
            boolean byttet = false;
            for (int j = 0; j < n - i - 1; j++) {
                sammenligninger++;
                if (steder.get(j).getMeter() > steder.get(j + 1).getMeter()) {
                    if (vis) {
                        System.out.println("  " + steder.get(j) + " og " + steder.get(j + 1) + " bytter plads");
                    }
                    Collections.swap(steder, j, j + 1);
                    ombytninger++;
                    byttet = true;
                }
            }
            if (vis) {
                System.out.println("Gennemløb " + (i + 1) + ": " + steder);
                System.out.println("  de sidste " + (i + 1) + " står nu på deres endelige plads");
                if (!byttet) {
                    System.out.println("  ingen ombytninger, listen er sorteret");
                }
                System.out.println();
            }
            if (!byttet) break;
        }
    }

    static void kør(String navn, List<Sted> steder, boolean visTrin) {
        sammenligninger = 0;
        ombytninger = 0;
        vis = visTrin;
        System.out.println("=== " + navn + " ===");
        if (vis) {
            System.out.println("Start: " + steder);
            System.out.println();
        }
        sorter(steder);
        System.out.println("Resultat: " + steder);
        System.out.println("sammenligninger: " + sammenligninger + ", ombytninger: " + ombytninger);
        System.out.println();
    }

    public static void main(String[] args) {
        kør("tilfældig", Data.tilfældig(), true);
        kør("sorteret", Data.sorteret(), false);
        kør("omvendt", Data.omvendt(), false);
    }
}
