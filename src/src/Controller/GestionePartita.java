package Controller;
import Model.*;
import View.GestioneInterfaccia;

public class GestionePartita {
    private GestioneInterfaccia view;
    private Giocatore g1;
    private Giocatore g2;
    private Mazzo mazzo;
    private Regolamento regolamento;

    // Il controller riceve la View al momento della creazione
    public GestionePartita(GestioneInterfaccia view) {
        this.view = view;
        this.mazzo = new Mazzo();
        this.regolamento = new Regolamento();
    }

    public void avvia() {
        view.stampaTitolo();

        // 1. Setup Giocatori (Uso la View per l'input)
        g1 = new Giocatore(view.chiediNomeGiocatore(1));
        g2 = new Giocatore(view.chiediNomeGiocatore(2));

        // 2. Setup Mazzo e Mano Iniziale
        mazzo.mescola();
        for (int i = 0; i < 3; i++) {
            g1.aggiungiCarta(mazzo.pescaCarta());
            g2.aggiungiCarta(mazzo.pescaCarta());
        }

        // 3. Game Loop (Continua finché i giocatori hanno carte in mano)
        while (!g1.getMano().isEmpty() && !g2.getMano().isEmpty()) {

            view.stampaStatoPartita(g1, g2);

            // G1 sceglie
            int indiceMossaG1 = view.chiediMossa(g1);
            Carta cartaGiocataG1 = g1.giocaCarta(indiceMossaG1);

            // G2 sceglie
            int indiceMossaG2 = view.chiediMossa(g2);
            Carta cartaGiocataG2 = g2.giocaCarta(indiceMossaG2);

            // Valutazione scontro tramite il Regolamento
            int esito = regolamento.valutaScontro(cartaGiocataG1, cartaGiocataG2);

            // Assegnazione punti e stampa risultato
            if (esito == 1) {
                g1.aggiungiPunto();
                view.stampaScontro(cartaGiocataG1, cartaGiocataG2, g1.getNome());
            } else if (esito == 2) {
                g2.aggiungiPunto();
                view.stampaScontro(cartaGiocataG1, cartaGiocataG2, g2.getNome());
            } else {
                view.stampaScontro(cartaGiocataG1, cartaGiocataG2, null); // Pareggio
            }

            // Pesca una nuova carta a fine turno SOLO se c'è!
            if (mazzo.haCarte()) {
                g1.aggiungiCarta(mazzo.pescaCarta());
            }
            if (mazzo.haCarte()) {
                g2.aggiungiCarta(mazzo.pescaCarta());
            }
        }

        // 4. Fine partita
        view.stampaVincitoreFinale(g1, g2);
    }
}