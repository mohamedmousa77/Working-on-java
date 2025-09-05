import java.util.Scanner;

public class Menu {
    private Scanner scanner;
    private MathOperations operazioni;
    private GestioneUtenti gestioneUtenti;

    public Menu() {
        scanner = new Scanner(System.in);
        operazioni = new MathOperations();
        gestioneUtenti = new GestioneUtenti();
    }

    public void mostraMenu() {
        int scelta;

        do {
            System.out.println("\n=== MENU PRINCIPALE ===");
            System.out.println("1. Operazioni Matematiche");
            System.out.println("2. Gestione Utenti");
            System.out.println("3. Esci");
            System.out.print("Scegli un'opzione: ");

            scelta = scanner.nextInt();
            scanner.nextLine();

            switch (scelta) {
                case 1:
                    menuOperazioniMatematiche();
                    break;
                case 2:
                    menuGestioneUtenti();
                    break;
                case 3:
                    System.out.println("Arrivederci!");
                    break;
                default:
                    System.out.println("Opzione non valida!");
            }
        } while (scelta != 3);
    }

    private void menuOperazioniMatematiche() {
        System.out.println("\n--- OPERAZIONI MATEMATICHE ---");
        System.out.println("1. Somma");
        System.out.println("2. Sottrazione");
        System.out.println("3. Moltiplicazione");
        System.out.println("4. Divisione");
        System.out.print("Scegli un'operazione: ");

        int operazione = scanner.nextInt();
        System.out.print("Inserisci il primo numero: ");
        double num1 = scanner.nextDouble();
        System.out.print("Inserisci il secondo numero: ");
        double num2 = scanner.nextDouble();

        try {
            double risultato = 0;
            switch (operazione) {
                case 1:
                    risultato = operazioni.somma(num1, num2);
                    System.out.println("Risultato: " + risultato);
                    break;
                case 2:
                    risultato = operazioni.sottrazione(num1, num2);
                    System.out.println("Risultato: " + risultato);
                    break;
                case 3:
                    risultato = operazioni.moltiplicazione(num1, num2);
                    System.out.println("Risultato: " + risultato);
                    break;
                case 4:
                    risultato = operazioni.divisione(num1, num2);
                    System.out.println("Risultato: " + risultato);
                    break;
                default:
                    System.out.println("Operazione non valida!");
            }
        } catch (ArithmeticException e) {
            System.out.println("Errore: " + e.getMessage());
        }
    }

    private void menuGestioneUtenti() {
        int scelta;

        do {
            System.out.println("\n--- GESTIONE UTENTI ---");
            System.out.println("1. Aggiungi utente");
            System.out.println("2. Rimuovi utente");
            System.out.println("3. Mostra utenti");
            System.out.println("4. Torna al menu principale");
            System.out.print("Scegli un'opzione: ");

            scelta = scanner.nextInt();
            scanner.nextLine(); // Consuma il newline

            switch (scelta) {
                case 1:
                    System.out.print("Inserisci il nome dell'utente: ");
                    String nome = scanner.nextLine();
                    gestioneUtenti.aggiungiUtente(nome);
                    break;
                case 2:
                    System.out.print("Inserisci il nome dell'utente da rimuovere: ");
                    String nomeDaRimuovere = scanner.nextLine();
                    gestioneUtenti.rimuoviUtente(nomeDaRimuovere);
                    break;
                case 3:
                    gestioneUtenti.mostraUtenti();
                    break;
                case 4:
                    System.out.println("Torno al menu principale...");
                    break;
                default:
                    System.out.println("Opzione non valida!");
            }
        } while (scelta != 4);
    }
}
