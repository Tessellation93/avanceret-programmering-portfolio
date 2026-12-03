public class Floyd {

    static String navn(Rum rum) {
        if (rum == null) {
            return "intet";
        }
        return rum.getNavn();
    }

    public static Rum findMøde(Rum head) {
        Rum langsom = head;
        Rum hurtig = head;
        int iteration = 0;

        System.out.printf("%-10s %-8s %-8s%n", "Iteration", "Langsom", "Hurtig");
        System.out.printf("%-10s %-8s %-8s%n", "Start", navn(langsom), navn(hurtig));

        while (hurtig != null && hurtig.getNæste() != null) {
            langsom = langsom.getNæste();
            hurtig = hurtig.getNæste().getNæste();
            iteration++;
            System.out.printf("%-10s %-8s %-8s%n", iteration, navn(langsom), navn(hurtig));
            if (langsom == hurtig) {
                return langsom;
            }
        }
        return null;
    }

    public static Rum findRingensStart(Rum head, Rum møde) {
        Rum fraStart = head;
        Rum fraMøde = møde;
        int trin = 0;

        System.out.printf("%-10s %-12s %-12s%n", "Trin", "Fra start", "Fra mødested");
        System.out.printf("%-10s %-12s %-12s%n", "Start", navn(fraStart), navn(fraMøde));

        while (fraStart != fraMøde) {
            fraStart = fraStart.getNæste();
            fraMøde = fraMøde.getNæste();
            trin++;
            System.out.printf("%-10s %-12s %-12s%n", trin, navn(fraStart), navn(fraMøde));
        }
        return fraStart;
    }

    public static int ringensLængde(Rum ringensStart) {
        int længde = 1;
        Rum aktuel = ringensStart.getNæste();
        while (aktuel != ringensStart) {
            længde++;
            aktuel = aktuel.getNæste();
        }
        return længde;
    }

    public static int halensLængde(Rum head, Rum ringensStart) {
        int længde = 0;
        Rum aktuel = head;
        while (aktuel != ringensStart) {
            længde++;
            aktuel = aktuel.getNæste();
        }
        return længde;
    }

    public static void undersøg(Rum head) {
        Rum møde = findMøde(head);
        if (møde == null) {
            System.out.println("Ingen ring. Haren nåede enden af ruten.");
            return;
        }
        System.out.println("Mødested: " + navn(møde));
        System.out.println();

        Rum start = findRingensStart(head, møde);
        System.out.println("Ringen starter i: " + navn(start));
        System.out.println("Ringens længde: " + ringensLængde(start));
        System.out.println("Halens længde: " + halensLængde(head, start));
    }

    public static void main(String[] args) {
        Rum a = new Rum("A");
        Rum b = new Rum("B");
        Rum c = new Rum("C");
        Rum d = new Rum("D");
        Rum e = new Rum("E");
        Rum f = new Rum("F");

        a.setNæste(b);
        b.setNæste(c);
        c.setNæste(d);
        d.setNæste(e);
        e.setNæste(c);

        System.out.println("=== Opgave 1 og 2: E peger på C ===");
        undersøg(a);

        e.setNæste(f);

        System.out.println();
        System.out.println("=== Opgave 3: E peger på F ===");
        undersøg(a);
    }
}
