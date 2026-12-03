public class Rum {

    private final String navn;
    private Rum næste;

    public Rum(String navn) {
        this.navn = navn;
    }

    public String getNavn() {
        return navn;
    }

    public Rum getNæste() {
        return næste;
    }

    public void setNæste(Rum næste) {
        this.næste = næste;
    }
}
