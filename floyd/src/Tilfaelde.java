public class Tilfaelde {

    static Rum byg(String... navne) {
        Rum head = null;
        Rum forrige = null;
        for (String navn : navne) {
            Rum rum = new Rum(navn);
            if (head == null) {
                head = rum;
            } else {
                forrige.setNæste(rum);
            }
            forrige = rum;
        }
        return head;
    }

    static void overskrift(String tekst) {
        System.out.println();
        System.out.println("=== " + tekst + " ===");
    }

    public static void main(String[] args) {
        overskrift("1. Tom rute (head er null)");
        Floyd.undersøg(null);

        overskrift("2. Ét rum der peger på sig selv");
        Rum alene = new Rum("A");
        alene.setNæste(alene);
        Floyd.undersøg(alene);

        overskrift("3. To forskellige rum med samme navn (B og B)");
        Rum a = new Rum("A");
        Rum b1 = new Rum("B");
        Rum b2 = new Rum("B");
        Rum c = new Rum("C");
        a.setNæste(b1);
        b1.setNæste(b2);
        b2.setNæste(c);
        c.setNæste(b2);
        Floyd.undersøg(a);
        System.out.println("Er de to B'er samme node? " + (b1 == b2));
        System.out.println("Har de samme navn? " + b1.getNavn().equals(b2.getNavn()));

        overskrift("4a. Uden ring, lige antal rum (4)");
        Floyd.undersøg(byg("A", "B", "C", "D"));

        overskrift("4b. Uden ring, ulige antal rum (3)");
        Floyd.undersøg(byg("A", "B", "C"));
    }
}
