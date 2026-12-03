import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Rygsaek {

    private final List<Genstand> genstande;
    private List<Genstand> valgte = new ArrayList<>();
    private List<Genstand> bedste = new ArrayList<>();
    private int nuværendeVærdi = 0;
    private int bedsteVærdi = 0;
    private int kald = 0;

    public Rygsaek(List<Genstand> genstande) {
        this.genstande = genstande;
    }

    public void udforsk(int indeks, int ledigPlads) {
        kald++;

        if (indeks == genstande.size()) {
            if (nuværendeVærdi > bedsteVærdi) {
                bedsteVærdi = nuværendeVærdi;
                bedste = new ArrayList<>(valgte);
            }
            return;
        }

        Genstand genstand = genstande.get(indeks);

        if (genstand.getKilo() <= ledigPlads) {
            valgte.add(genstand);
            nuværendeVærdi = nuværendeVærdi + genstand.getVærdi();
            udforsk(indeks + 1, ledigPlads - genstand.getKilo());
            valgte.remove(valgte.size() - 1);
            nuværendeVærdi = nuværendeVærdi - genstand.getVærdi();
        }

        udforsk(indeks + 1, ledigPlads);
    }

    public List<Genstand> getBedste() {
        return bedste;
    }

    public int getBedsteVærdi() {
        return bedsteVærdi;
    }

    public int getKald() {
        return kald;
    }

    public static List<Genstand> grådig(List<Genstand> genstande, int kapacitet) {
        List<Genstand> sorteret = new ArrayList<>(genstande);
        sorteret.sort(Comparator.comparingDouble((Genstand g) -> (double) g.getVærdi() / g.getKilo()).reversed());

        List<Genstand> valgte = new ArrayList<>();
        int ledigPlads = kapacitet;
        for (Genstand genstand : sorteret) {
            if (genstand.getKilo() <= ledigPlads) {
                valgte.add(genstand);
                ledigPlads = ledigPlads - genstand.getKilo();
            }
        }
        return valgte;
    }

    private static int samletKilo(List<Genstand> liste) {
        int sum = 0;
        for (Genstand genstand : liste) {
            sum = sum + genstand.getKilo();
        }
        return sum;
    }

    private static int samletVærdi(List<Genstand> liste) {
        int sum = 0;
        for (Genstand genstand : liste) {
            sum = sum + genstand.getVærdi();
        }
        return sum;
    }

    public static void main(String[] args) {
        List<Genstand> genstande = new ArrayList<>();
        genstande.add(new Genstand("Guldbarre", 6, 30));
        genstande.add(new Genstand("Sølvskål", 5, 20));
        genstande.add(new Genstand("Maleri", 5, 20));
        genstande.add(new Genstand("Ur", 1, 3));
        genstande.add(new Genstand("Bog", 2, 4));

        int kapacitet = 10;

        List<Genstand> grådigt = grådig(genstande, kapacitet);
        System.out.println("Grådig løsning:");
        System.out.println("  " + grådigt);
        System.out.println("  " + samletKilo(grådigt) + " kg, " + samletVærdi(grådigt) + " kr");

        Rygsaek rygsæk = new Rygsaek(genstande);
        rygsæk.udforsk(0, kapacitet);
        System.out.println("Backtracking:");
        System.out.println("  " + rygsæk.getBedste());
        System.out.println("  " + samletKilo(rygsæk.getBedste()) + " kg, " + rygsæk.getBedsteVærdi() + " kr");
        System.out.println("  kald af udforsk: " + rygsæk.getKald());
    }
}
