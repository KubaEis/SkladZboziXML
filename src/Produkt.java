public class Produkt {
    private int id;
    private String nazev;
    private double cena;
    private int pocet;

    public Produkt(int id, String nazev, double cena, int pocet) {
        this.id = id;
        this.nazev = nazev;
        this.cena = cena;
        this.pocet = pocet;
    }

    public int getId() { return id; }
    public String getNazev() { return nazev; }
    public double getCena() { return cena; }
    public int getPocet() { return pocet; }

    @Override
    public String toString() {
        return "ID: " + id + " | Název: " + nazev + " | Cena: " + cena + " | Počet: " + pocet;
    }
}