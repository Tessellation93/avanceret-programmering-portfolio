public class Sted {

    private final String navn;
    private final int meter;

    public Sted(String navn, int meter) {
        this.navn = navn;
        this.meter = meter;
    }

    public String getNavn() {
        return navn;
    }

    public int getMeter() {
        return meter;
    }

    @Override
    public String toString() {
        return navn + " (" + meter + " m)";
    }
}
