import java.util.ArrayDeque;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Random;

public class QueueBenchmark {

    static final int ANTAL = 1_000_000;
    static final int KØRSLER = 5;

    public static void main(String[] args) {
        demoRækkefølge();

        List<Integer> tal = new ArrayList<>();
        for (int i = 0; i < ANTAL; i++) tal.add(i);
        Collections.shuffle(tal, new Random(42));

        System.out.println("\n=== Del 4: tid for " + ANTAL + " indsæt + " + ANTAL + " udtag ===");
        for (int kørsel = 1; kørsel <= KØRSLER; kørsel++) {
            System.out.println("\n--- Kørsel " + kørsel + (kørsel == 1 ? " (opvarmning)" : "") + " ---");

            PriorityQueue<Integer> pq = new PriorityQueue<>();
            long start = System.nanoTime();
            for (int x : tal) pq.offer(x);
            long ind = System.nanoTime() - start;
            start = System.nanoTime();
            while (!pq.isEmpty()) pq.poll();
            long ud = System.nanoTime() - start;
            System.out.printf("PriorityQueue    | indsæt: %,14d ns | tag ud: %,14d ns%n", ind, ud);

            ArrayDeque<Integer> kø = new ArrayDeque<>();
            start = System.nanoTime();
            for (int x : tal) kø.offer(x);
            ind = System.nanoTime() - start;
            start = System.nanoTime();
            while (!kø.isEmpty()) kø.poll();
            ud = System.nanoTime() - start;
            System.out.printf("ArrayDeque (kø)  | indsæt: %,14d ns | tag ud: %,14d ns%n", ind, ud);

            ArrayDeque<Integer> stak = new ArrayDeque<>();
            start = System.nanoTime();
            for (int x : tal) stak.push(x);
            ind = System.nanoTime() - start;
            start = System.nanoTime();
            while (!stak.isEmpty()) stak.pop();
            ud = System.nanoTime() - start;
            System.out.printf("ArrayDeque (stak)| indsæt: %,14d ns | tag ud: %,14d ns%n", ind, ud);
        }
    }

    static void demoRækkefølge() {
        int[] input = {5, 1, 4, 2, 3};

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        ArrayDeque<Integer> kø = new ArrayDeque<>();
        ArrayDeque<Integer> stak = new ArrayDeque<>();
        for (int x : input) {
            pq.offer(x);
            kø.offer(x);
            stak.push(x);
        }

        System.out.println("=== Demo: indsat i rækkefølgen 5, 1, 4, 2, 3 ===");
        System.out.print("PriorityQueue (mindste først): ");
        while (!pq.isEmpty()) System.out.print(pq.poll() + " ");
        System.out.print("\nArrayDeque som kø (FIFO)     : ");
        while (!kø.isEmpty()) System.out.print(kø.poll() + " ");
        System.out.print("\nArrayDeque som stak (LIFO)   : ");
        while (!stak.isEmpty()) System.out.print(stak.pop() + " ");
        System.out.println();
    }
}
