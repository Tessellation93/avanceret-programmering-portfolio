import java.util.HashSet;
import java.util.Set;

public class Logbog {

    public static boolean harRing(Rum head) {
        return harRing(head, new HashSet<>());
    }

    public static boolean harRing(Rum head, Set<Rum> besøgte) {
        Rum aktuel = head;
        while (aktuel != null) {
            if (!besøgte.add(aktuel)) {
                return true;
            }
            aktuel = aktuel.getNæste();
        }
        return false;
    }
}
