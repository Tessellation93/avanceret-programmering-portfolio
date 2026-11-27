import java.util.*;

public class Data {

    static List<Sted> tilfældig() {
        List<Sted> steder = new ArrayList<>();
        steder.add(new Sted("Lyngby Station", 6700));
        steder.add(new Sted("Taarbæk Havn", 300));
        steder.add(new Sted("Karen Blixen Museet", 8700));
        steder.add(new Sted("Strandvejen 329", 1800));
        steder.add(new Sted("EK Firskovvej", 9200));
        steder.add(new Sted("Taarbæk", 700));
        steder.add(new Sted("Frilandsmuseet", 6200));
        steder.add(new Sted("Klampenborg Station", 2700));
        steder.add(new Sted("Hellerup Station", 10200));
        steder.add(new Sted("Charlottenlund Fort", 6200));
        return steder;
    }

    static List<Sted> sorteret() {
        List<Sted> steder = tilfældig();
        steder.sort(Comparator.comparingInt(Sted::getMeter));
        return steder;
    }

    static List<Sted> omvendt() {
        List<Sted> steder = sorteret();
        Collections.reverse(steder);
        return steder;
    }
}
