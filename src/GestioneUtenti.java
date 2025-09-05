import java.util.ArrayList;

public class GestioneUtenti {
    private ArrayList<String> utenti;

    public GestioneUtenti() {
        utenti = new ArrayList<>();
    }

    // Aggiungi utente
    public void aggiungiUtente(String nome) {
        utenti.add(nome);
        System.out.println("Utente '" + nome + "' aggiunto con successo!");
    }

    // Rimuovi utente
    public void rimuoviUtente(String nome) {
        if (utenti.remove(nome)) {
            System.out.println("Utente '" + nome + "' rimosso con successo!");
        } else {
            System.out.println("Utente '" + nome + "' non trovato!");
        }
    }

    // Mostra tutti gli utenti
    public void mostraUtenti() {
        System.out.println("\n--- LISTA UTENTI ---");
        if (utenti.isEmpty()) {
            System.out.println("Nessun utente registrato.");
        } else {
            for (int i = 0; i < utenti.size(); i++) {
                System.out.println((i + 1) + ". " + utenti.get(i));
            }
        }
    }
}
