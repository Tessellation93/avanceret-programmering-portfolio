public class FloydStille {

    public static boolean harRing(Rum head) {
        Rum langsom = head;
        Rum hurtig = head;

        while (hurtig != null && hurtig.getNæste() != null) {
            langsom = langsom.getNæste();
            hurtig = hurtig.getNæste().getNæste();
            if (langsom == hurtig) {
                return true;
            }
        }
        return false;
    }
}
