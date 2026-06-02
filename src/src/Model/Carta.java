package Model;

public class Carta {

    private String nome;
    private String elemento; // "Fuoco", " Acqua " ecc..
    private int potenza; // da 1 a 10

    public Carta(String nome, String elemento, int potenza) {
        this.nome = nome;
        this.elemento = elemento;
        this.potenza = potenza;
    }

    public String getNome() {
        return nome;
    }

    public String getElemento() {
        return elemento;
    }
    public int getPotenza() {
        return potenza;
    }
}
