package Model;

public class Regolamento {

    // Restituisce 1 se vince carta1, 2 se vince carta2, 0 se pareggio
    public int valutaScontro(Carta c1, Carta c2) {
        String el1 = c1.getElemento();
        String el2 = c2.getElemento();

        // Stesso elemento -> vince la potenza
        if (el1.equals(el2)) {
            if (c1.getPotenza() > c2.getPotenza()) return 1;
            if (c2.getPotenza() > c1.getPotenza()) return 2;
            return 0; // Pareggio assoluto
        }

        // Vantaggi elementali: Acqua > Fuoco > Pianta > Acqua
        if (el1.equals("Acqua") && el2.equals("Fuoco")) return 1;
        if (el1.equals("Fuoco") && el2.equals("Pianta")) return 1;
        if (el1.equals("Pianta") && el2.equals("Acqua")) return 1;

        // Se non ha vinto la carta1, per forza ha vinto la carta2
        return 2;
    }
}