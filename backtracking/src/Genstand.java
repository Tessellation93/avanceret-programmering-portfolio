public class Genstand {

    private final String navn;
    private final int kilo;
    private final int værdi;

    public Genstand(String navn, int kilo, int værdi) {
        this.navn = navn;
        this.kilo = kilo;
        this.værdi = værdi;
    }

    public String getNavn() {
        return navn;
    }

    public int getKilo() {
        return kilo;
    }

    public int getVærdi() {
        return værdi;
    }

    @Override
    public String toString() {
        return navn + " (" + kilo + " kg, " + værdi + " kr)";
    }
}
