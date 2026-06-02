package Model;

import java.util.ArrayList;
import java.util.Collections;

public class Mazzo {

    private ArrayList<Carta> carte;

    public Mazzo() {
        carte = new ArrayList<>();

        carte.add(new Carta("Drago Rosso", "Fuoco", 8));
        carte.add(new Carta("Vampata", "Fuoco", 5));
        carte.add(new Carta("Vulcano", "Fuoco", 10));
        carte.add(new Carta("Scintilla", "Fuoco", 2));
        carte.add(new Carta("Demone", "Fuoco", 7));

        carte.add(new Carta("Tsunami", "Acqua", 9));
        carte.add(new Carta("Goccia", "Acqua", 1));
        carte.add(new Carta("Kraken", "Acqua", 8));
        carte.add(new Carta("Onda", "Acqua", 5));
        carte.add(new Carta("Tritone", "Acqua", 6));

        carte.add(new Carta("Ent Antico", "Pianta", 9));
        carte.add(new Carta("Rovo", "Pianta", 4));
        carte.add(new Carta("Foresta", "Pianta", 8));
        carte.add(new Carta("Seme", "Pianta", 2));
        carte.add(new Carta("Liana", "Pianta", 5));
        carte.add(new Carta("Tempesta", "Acqua", 7));

    }

    public void mescola(){
        Collections.shuffle(carte);
    }

    public Carta pescaCarta() {
        if (!carte.isEmpty()) {
            return carte.remove(0); // Pesca dalla cima
        }
        return null;
    }

    public boolean haCarte() {
        return !carte.isEmpty();
    }
}
