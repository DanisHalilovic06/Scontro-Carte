package Model;
import java.util.ArrayList;

public class Giocatore {
    private String nome;
    private int punti;
    private ArrayList<Carta> mano;

    public Giocatore(String nome) {
        this.nome = nome;
        this.punti = 0;
        this.mano = new ArrayList<>();
    }

    public void aggiungiCarta(Carta c) {
        mano.add(c);
    }

    // Rimuove la carta dalla mano e la restituisce
    public Carta giocaCarta(int indice) {
        return mano.remove(indice);
    }

    public void aggiungiPunto() {
        this.punti++;
    }

    public String getNome() { return nome; }
    public int getPunti() { return punti; }
    public ArrayList<Carta> getMano() { return mano; }
}