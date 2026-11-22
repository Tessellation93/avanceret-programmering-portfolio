import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetBenchmark {

    static final int ANTAL = 200_000;
    static final int KØRSLER = 5;

    public static void main(String[] args) {
        List<Student> studerende = new ArrayList<>();
        for (int i = 0; i < ANTAL; i++) {
            studerende.add(new Student(i, "Student" + i));
        }
        Collections.shuffle(studerende, new java.util.Random(42));

        System.out.println("=== Del 3: TreeSet vs HashSet (" + ANTAL + " objekter) ===");
        for (int kørsel = 1; kørsel <= KØRSLER; kørsel++) {
            System.out.println("\n--- Kørsel " + kørsel + (kørsel == 1 ? " (opvarmning)" : "") + " ---");
            mål("TreeSet", new TreeSet<>(), studerende);
            mål("HashSet", new HashSet<>(), studerende);
        }

        demonstrerEqualsOgHashCode();
    }

    static void mål(String navn, Set<Student> mængde, List<Student> data) {
        long start = System.nanoTime();
        for (Student s : data) {
            mængde.add(s);
        }
        long addTid = System.nanoTime() - start;

        start = System.nanoTime();
        int fundet = 0;
        for (Student s : data) {
            if (mængde.contains(s)) fundet++;
        }
        long findTid = System.nanoTime() - start;

        start = System.nanoTime();
        for (Student s : data) {
            mængde.remove(s);
        }
        long removeTid = System.nanoTime() - start;

        System.out.printf("%s | add: %,13d ns | contains: %,13d ns | remove: %,13d ns | (fundet %d)%n",
                navn, addTid, findTid, removeTid, fundet);
    }

    static void demonstrerEqualsOgHashCode() {
        System.out.println("\n=== Demo: to forskellige objekter med samme id ===");
        Student a = new Student(1, "Anna");
        Student b = new Student(1, "Anna igen");

        Set<Student> hash = new HashSet<>();
        hash.add(a);
        hash.add(b);

        Set<Student> træ = new TreeSet<>();
        træ.add(a);
        træ.add(b);

        System.out.println("a.equals(b): " + a.equals(b));
        System.out.println("a.compareTo(b): " + a.compareTo(b));
        System.out.println("HashSet størrelse: " + hash.size() + " (bruger hashCode + equals)");
        System.out.println("TreeSet størrelse: " + træ.size() + " (bruger kun compareTo)");
    }
}
