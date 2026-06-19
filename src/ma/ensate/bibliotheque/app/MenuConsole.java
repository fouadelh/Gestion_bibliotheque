package ma.ensate.bibliotheque.app;

import ma.ensate.bibliotheque.exceptions.*;
import ma.ensate.bibliotheque.models.*;
import ma.ensate.bibliotheque.services.BibliothequeService;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class MenuConsole {
    private BibliothequeService bibliotheque;
    private Scanner scanner;

    public MenuConsole() {
        bibliotheque = new BibliothequeService();
        scanner = new Scanner(System.in);
    }

    public void demarrer() {
        int choix;
        do {
            afficherMenu();
            choix = lireChoix();
            traiterChoix(choix);
        } while (choix != 0);
        scanner.close();
    }

    private void afficherMenu() {
        System.out.println("\n===== Gestion Bibliothèque =====");
        System.out.println("1. Ajouter un document");
        System.out.println("2. Ajouter un utilisateur");
        System.out.println("3. Afficher tous les documents");
        System.out.println("4. Afficher tous les utilisateurs");
        System.out.println("5. Rechercher un document");
        System.out.println("6. Emprunter un document");
        System.out.println("7. Retourner un document");
        System.out.println("8. Afficher les emprunts d'un utilisateur");
        System.out.println("9. Afficher tous les emprunts");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private int lireChoix() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void traiterChoix(int choix) {
        try {
            switch (choix) {
                case 1: ajouterDocument(); break;
                case 2: ajouterUtilisateur(); break;
                case 3: afficherDocuments(); break;
                case 4: afficherUtilisateurs(); break;
                case 5: rechercherDocument(); break;
                case 6: emprunterDocument(); break;
                case 7: retournerDocument(); break;
                case 8: afficherEmpruntsUtilisateur(); break;
                case 9: afficherTousEmprunts(); break;
                case 0: System.out.println("Au revoir!"); break;
                default: System.out.println("Choix invalide!"); break;
            }
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void ajouterDocument() {
        try {
            System.out.println("\n--- Type de document ---");
            System.out.println("1. Livre");
            System.out.println("2. Magazine");
            System.out.println("3. Mémoire");
            System.out.print("Votre choix : ");
            int type = lireChoix();

            System.out.print("Identifiant : ");
            String id = scanner.nextLine();
            System.out.print("Titre : ");
            String titre = scanner.nextLine();
            System.out.print("Auteur : ");
            String auteur = scanner.nextLine();
            System.out.print("Année de publication : ");
            int annee = lireEntier();

            Document doc;
            switch (type) {
                case 1:
                    System.out.print("Nombre de pages : ");
                    int pages = lireEntier();
                    System.out.print("Genre : ");
                    String genre = scanner.nextLine();
                    doc = new Livre(id, titre, auteur, annee, pages, genre);
                    break;
                case 2:
                    System.out.print("Numéro d'édition : ");
                    int numero = lireEntier();
                    System.out.print("Mois de publication : ");
                    String mois = scanner.nextLine();
                    doc = new Magazine(id, titre, auteur, annee, numero, mois);
                    break;
                case 3:
                    System.out.print("Niveau (Licence/Master/Doctorat) : ");
                    String niveau = scanner.nextLine();
                    System.out.print("Encadrant : ");
                    String encadrant = scanner.nextLine();
                    doc = new Memoire(id, titre, auteur, annee, niveau, encadrant);
                    break;
                default:
                    System.out.println("Type invalide!");
                    return;
            }
            bibliotheque.ajouterDocument(doc);
            System.out.println("Document ajouté avec succès!");
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void ajouterUtilisateur() {
        try {
            System.out.println("\n--- Type d'utilisateur ---");
            System.out.println("1. Étudiant");
            System.out.println("2. Enseignant");
            System.out.print("Votre choix : ");
            int type = lireChoix();

            System.out.print("Identifiant : ");
            String id = scanner.nextLine();
            System.out.print("Nom : ");
            String nom = scanner.nextLine();
            System.out.print("Email : ");
            String email = scanner.nextLine();

            Utilisateur utilisateur;
            switch (type) {
                case 1:
                    System.out.print("Filière : ");
                    String filiere = scanner.nextLine();
                    System.out.print("Niveau : ");
                    String niveau = scanner.nextLine();
                    utilisateur = new Etudiant(id, nom, email, filiere, niveau);
                    break;
                case 2:
                    System.out.print("Département : ");
                    String dept = scanner.nextLine();
                    System.out.print("Spécialité : ");
                    String specialite = scanner.nextLine();
                    utilisateur = new Enseignant(id, nom, email, dept, specialite);
                    break;
                default:
                    System.out.println("Type invalide!");
                    return;
            }
            bibliotheque.ajouterUtilisateur(utilisateur);
            System.out.println("Utilisateur ajouté avec succès!");
        } catch (EmailDejaExisteException e) {
            System.out.println("Erreur: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void afficherDocuments() {
        System.out.println("\n--- Documents ---");
        for (Document d : bibliotheque.afficherTousDocuments()) {
            System.out.println(d);
        }
    }

    private void afficherUtilisateurs() {
        System.out.println("\n--- Utilisateurs ---");
        for (Utilisateur u : bibliotheque.afficherTousUtilisateurs()) {
            System.out.println(u);
        }
    }

    private void rechercherDocument() {
        System.out.println("\n--- Rechercher un document ---");
        System.out.println("1. Par identifiant");
        System.out.println("2. Par titre");
        System.out.print("Votre choix : ");
        int type = lireChoix();

        try {
            Document doc;
            switch (type) {
                case 1:
                    System.out.print("Identifiant : ");
                    String id = scanner.nextLine();
                    doc = bibliotheque.rechercherDocumentParId(id);
                    break;
                case 2:
                    System.out.print("Titre : ");
                    String titre = scanner.nextLine();
                    doc = bibliotheque.rechercherDocumentParTitre(titre);
                    break;
                default:
                    System.out.println("Type invalide!");
                    return;
            }
            System.out.println(doc);
        } catch (DocumentIntrouvableException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void emprunterDocument() {
        try {
            System.out.print("Identifiant utilisateur : ");
            String idUtilisateur = scanner.nextLine();
            System.out.print("Identifiant document : ");
            String idDocument = scanner.nextLine();
            System.out.print("Date de retour (yyyy-MM-dd) : ");
            String dateStr = scanner.nextLine();

            LocalDate dateRetour;
            try {
                dateRetour = LocalDate.parse(dateStr);
            } catch (DateTimeParseException e) {
                System.out.println("Format de date invalide!");
                return;
            }

            Emprunt emprunt = bibliotheque.emprunterDocument(idUtilisateur, idDocument, dateRetour);
            System.out.println("Document emprunté avec succès: " + emprunt);
        } catch (Exception e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void retournerDocument() {
        try {
            System.out.print("Identifiant document : ");
            String idDocument = scanner.nextLine();
            bibliotheque.retournerDocument(idDocument);
            System.out.println("Document retourné avec succès!");
        } catch (DocumentIntrouvableException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void afficherEmpruntsUtilisateur() {
        try {
            System.out.print("Identifiant utilisateur : ");
            String idUtilisateur = scanner.nextLine();
            for (Emprunt e : bibliotheque.afficherEmpruntsParUtilisateur(idUtilisateur)) {
                System.out.println(e);
            }
        } catch (UtilisateurIntrouvableException e) {
            System.out.println("Erreur: " + e.getMessage());
        }
    }

    private void afficherTousEmprunts() {
        System.out.println("\n--- Emprunts en cours ---");
        for (Emprunt e : bibliotheque.afficherTousEmprunts()) {
            System.out.println(e);
        }
    }

    private int lireEntier() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static void main(String[] args) {
        new MenuConsole().demarrer();
    }
}