import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ListBenchmark {

    static final int N = 500_000;
    static final int MIDT = 250_000;
    static final int KØRSLER = 5;

    public static void main(String[] args) {
        System.out.println("=== Del 1: ArrayList vs LinkedList (n = " + N + ") ===");
        for (int kørsel = 1; kørsel <= KØRSLER; kørsel++) {
            System.out.println("\n--- Kørsel " + kørsel + (kørsel == 1 ? " (opvarmning)" : "") + " ---");
            måleListe("ArrayList ", new ArrayList<>());
            måleListe("LinkedList", new LinkedList<>());
        }
    }

    static void måleListe(String navn, List<Integer> liste) {
        for (int i = 0; i < N; i++) {
            liste.add(i);
        }
        long start = System.nanoTime();
        liste.get(MIDT);
        long getTid = System.nanoTime() - start;
        start = System.nanoTime();
        liste.add(MIDT, 99);
        long addMidtTid = System.nanoTime() - start;
        start = System.nanoTime();
        liste.remove(MIDT);
        long removeMidtTid = System.nanoTime() - start;
        start = System.nanoTime();
        for (int i = 0; i < 10_000; i++) {
            liste.add(0, 99);
        }
        long addForrestTid = System.nanoTime() - start;

        System.out.printf("%s | get(mid): %,10d ns | add(mid): %,10d ns | remove(mid): %,10d ns | add(0) x10.000: %,12d ns%n",
                navn, getTid, addMidtTid, removeMidtTid, addForrestTid);
    }
}
