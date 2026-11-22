import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SearchBenchmark {

    static final int N = 500_000;
    static final int KØRSLER = 5;

    public static void main(String[] args) {
        List<Integer> liste = new ArrayList<>();
        Set<Integer> mængde = new HashSet<>();
        for (int i = 0; i < N; i++) {
            liste.add(i);
            mængde.add(i);
        }

        int forrest = 0;
        int bagerst = N - 1;
        int findesIkke = -1;

        System.out.println("=== Del 2: contains() i ArrayList vs HashSet (n = " + N + ") ===");
        for (int kørsel = 1; kørsel <= KØRSLER; kørsel++) {
            System.out.println("\n--- Kørsel " + kørsel + (kørsel == 1 ? " (opvarmning)" : "") + " ---");
            mål("ArrayList forrest   ", liste, forrest);
            mål("ArrayList bagerst   ", liste, bagerst);
            mål("ArrayList findes ik.", liste, findesIkke);
            mål("HashSet   forrest   ", mængde, forrest);
            mål("HashSet   bagerst   ", mængde, bagerst);
            mål("HashSet   findes ik.", mængde, findesIkke);
        }
    }

    static void mål(String navn, java.util.Collection<Integer> samling, int søgeværdi) {
        long start = System.nanoTime();
        boolean fundet = samling.contains(søgeværdi);
        long tid = System.nanoTime() - start;
        System.out.printf("%s | contains(%d) = %-5b | %,12d ns%n", navn, søgeværdi, fundet, tid);
    }
}
