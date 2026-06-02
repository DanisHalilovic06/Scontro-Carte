package Model;

public class Carta {

    private String nome;
    private String elemento;
    private int potenza;

    public Carta(String nome, String elemento, int potenza) {
        this.nome = nome;
        this.elemento = elemento;
        this.potenza = potenza;
    }

    public String getNome() {
        return nome;

    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getElemento() {
        return elemento;
    }
    public void setElemento(String elemento) {
        this.elemento = elemento;
    }
    public int getPotenza() {
        return potenza;
    }
    public void setPotenza(int potenza) {
        this.potenza = potenza;
    }
}
