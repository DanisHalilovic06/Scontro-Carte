package View;
import Model.Carta;
import Model.Giocatore;
import java.util.Scanner;

public class GestioneInterfaccia {
    private Scanner scanner;

    public GestioneInterfaccia() {
        this.scanner = new Scanner(System.in);
    }

    public void stampaTitolo() {
        System.out.println("\n=== SCONTRO ELEMENTALE ===");
    }

    public String chiediNomeGiocatore(int numero) {
        System.out.print("Inserisci il nome del Giocatore " + numero + ": ");
        return scanner.nextLine();
    }

    public void stampaStatoPartita(Giocatore g1, Giocatore g2) {
        System.out.println("\n--- PUNTEGGIO ---");
        System.out.println(g1.getNome() + ": " + g1.getPunti() + " | " + g2.getNome() + ": " + g2.getPunti());
    }

    public int chiediMossa(Giocatore g) {
        System.out.println("\nTurno di: " + g.getNome());
        System.out.println("La tua mano:");

        for (int i = 0; i < g.getMano().size(); i++) {
            Carta c = g.getMano().get(i);
            System.out.println((i + 1) + ". " + c.getNome() + " [" + c.getElemento() + " - Potenza: " + c.getPotenza() + "]");
        }

        int scelta = 0;
        // Ciclo di controllo base per evitare errori di input
        while (scelta < 1 || scelta > g.getMano().size()) {
            System.out.print("Scegli la carta da giocare (1-" + g.getMano().size() + "): ");
            try {
                scelta = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Inserisci un numero valido!");
            }
        }
        return scelta - 1; // Ritorno l'indice corretto per l'ArrayList (da 0)
    }

    public void stampaScontro(Carta c1, Carta c2, String nomeVincitore) {
        System.out.println("\n*** SCONTRO! ***");
        System.out.println(c1.getNome() + " [" + c1.getElemento() + "-" + c1.getPotenza() + "]  VS  "
                + c2.getNome() + " [" + c2.getElemento() + "-" + c2.getPotenza() + "]");

        if (nomeVincitore == null) {
            System.out.println("Risultato: PAREGGIO! Nessun punto assegnato.");
        } else {
            System.out.println("Risultato: Vince " + nomeVincitore + "!");
        }
        System.out.println("------------------\n");
    }

    public void stampaVincitoreFinale(Giocatore g1, Giocatore g2) {
        System.out.println("\n=== FINE PARTITA ===");
        System.out.println("Punteggio Finale -> " + g1.getNome() + ": " + g1.getPunti() + " | " + g2.getNome() + ": " + g2.getPunti());

        if (g1.getPunti() > g2.getPunti()) {
            System.out.println("🏆 IL VINCITORE È " + g1.getNome().toUpperCase() + "!");
        } else if (g2.getPunti() > g1.getPunti()) {
            System.out.println("🏆 IL VINCITORE È " + g2.getNome().toUpperCase() + "!");
        } else {
            System.out.println("🤝 LA PARTITA FINISCE IN PARITÀ!");
        }
    }
}