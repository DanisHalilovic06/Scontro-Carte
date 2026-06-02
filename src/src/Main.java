import Controller.GestionePartita;
import View.GestioneInterfaccia;

public class Main {
    public static void main(String[] args) {

        // Creo la View (I/O)
        GestioneInterfaccia view = new GestioneInterfaccia();

        // Creo il Controller passando la View
        GestionePartita partita = new GestionePartita(view);

        // Faccio partire il gioco
        partita.avvia();
    }
}