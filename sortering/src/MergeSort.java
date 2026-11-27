import java.util.*;
import java.util.stream.Collectors;

public class MergeSort {

    static int sammenligninger;
    static boolean vis;

    static String navne(List<Sted> liste) {
        return liste.stream().map(s -> s.getNavn() + " " + s.getMeter()).collect(Collectors.joining(", ", "[", "]"));
    }

    static List<Sted> mergeSort(List<Sted> liste, int dybde) {
        String indrykning = "    ".repeat(dybde);
        if (liste.size() <= 1) {
            return liste;
        }
        int midt = liste.size() / 2;
        List<Sted> venstre = new ArrayList<>(liste.subList(0, midt));
        List<Sted> højre = new ArrayList<>(liste.subList(midt, liste.size()));
        if (vis) {
            System.out.println(indrykning + "deler " + navne(liste));
            System.out.println(indrykning + "  i " + navne(venstre) + " og " + navne(højre));
        }
        venstre = mergeSort(venstre, dybde + 1);
        højre = mergeSort(højre, dybde + 1);
        List<Sted> resultat = flet(venstre, højre);
        if (vis) {
            System.out.println(indrykning + "fletter " + navne(venstre) + " og " + navne(højre));
            System.out.println(indrykning + "  til " + navne(resultat));
        }
        return resultat;
    }

    static List<Sted> flet(List<Sted> venstre, List<Sted> højre) {
        List<Sted> resultat = new ArrayList<>();
        int l = 0;
        int r = 0;
        while (l < venstre.size() && r < højre.size()) {
            sammenligninger++;
            if (venstre.get(l).getMeter() <= højre.get(r).getMeter()) {
                resultat.add(venstre.get(l));
                l++;
            } else {
                resultat.add(højre.get(r));
                r++;
            }
        }
        while (l < venstre.size()) {
            resultat.add(venstre.get(l));
            l++;
        }
        while (r < højre.size()) {
            resultat.add(højre.get(r));
            r++;
        }
        return resultat;
    }

    static void kør(String navn, List<Sted> steder, boolean visTrin) {
        sammenligninger = 0;
        vis = visTrin;
        System.out.println("=== " + navn + " ===");
        List<Sted> resultat = mergeSort(steder, 0);
        System.out.println("Resultat: " + resultat);
        System.out.println("sammenligninger: " + sammenligninger);
        System.out.println();
    }

    public static void main(String[] args) {
        kør("tilfældig", Data.tilfældig(), true);
        kør("sorteret", Data.sorteret(), false);
        kør("omvendt", Data.omvendt(), false);
    }
}
