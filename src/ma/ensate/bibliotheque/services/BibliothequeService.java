package ma.ensate.bibliotheque.services;

import ma.ensate.bibliotheque.exceptions.*;
import ma.ensate.bibliotheque.models.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class BibliothequeService {
    private Gestionnaire<Document> gestionDocuments;
    private Gestionnaire<Utilisateur> gestionUtilisateurs;
    private ArrayList<Emprunt> emprunts;
    private HashSet<String> emailsUtilisateurs;

    public BibliothequeService() {
        gestionDocuments = new Gestionnaire<>();
        gestionUtilisateurs = new Gestionnaire<>();
        emprunts = new ArrayList<>();
        emailsUtilisateurs = new HashSet<>();
    }

    public void ajouterDocument(Document document) throws Exception {
        for (Document d : gestionDocuments.getElements()) {
            if (d.getIdentifiant().equals(document.getIdentifiant())) {
                throw new Exception("Document avec identifiant " + document.getIdentifiant() + " existe déjà");
            }
        }
        gestionDocuments.ajouter(document);
    }

    public void ajouterUtilisateur(Utilisateur utilisateur) throws EmailDejaExisteException {
        if (emailsUtilisateurs.contains(utilisateur.getEmail())) {
            throw new EmailDejaExisteException("L'email " + utilisateur.getEmail() + " existe déjà");
        }
        emailsUtilisateurs.add(utilisateur.getEmail());
        gestionUtilisateurs.ajouter(utilisateur);
    }

    public ArrayList<Document> afficherTousDocuments() {
        return gestionDocuments.getElements();
    }

    public ArrayList<Utilisateur> afficherTousUtilisateurs() {
        return gestionUtilisateurs.getElements();
    }

    public Document rechercherDocumentParId(String id) throws DocumentIntrouvableException {
        for (Document d : gestionDocuments.getElements()) {
            if (d.getIdentifiant().equals(id)) {
                return d;
            }
        }
        throw new DocumentIntrouvableException("Document avec identifiant " + id + " introuvable");
    }

    public Document rechercherDocumentParTitre(String titre) throws DocumentIntrouvableException {
        for (Document d : gestionDocuments.getElements()) {
            if (d.getTitre().toLowerCase().contains(titre.toLowerCase())) {
                return d;
            }
        }
        throw new DocumentIntrouvableException("Document avec titre '" + titre + "' introuvable");
    }

    public Emprunt emprunterDocument(String idUtilisateur, String idDocument, LocalDate dateRetour) throws UtilisateurIntrouvableException, DocumentIntrouvableException, DocumentIndisponibleException {
        Utilisateur utilisateur = null;
        for (Utilisateur u : gestionUtilisateurs.getElements()) {
            if (u.getIdentifiant().equals(idUtilisateur)) {
                utilisateur = u;
                break;
            }
        }
        if (utilisateur == null) {
            throw new UtilisateurIntrouvableException("Utilisateur avec identifiant " + idUtilisateur + " introuvable");
        }

        Document document = rechercherDocumentParId(idDocument);

        if (!document.isDisponible()) {
            throw new DocumentIndisponibleException("Le document " + document.getTitre() + " n'est pas disponible");
        }

        document.setDisponible(false);
        Emprunt emprunt = new Emprunt(utilisateur, document, LocalDate.now(), dateRetour);
        emprunts.add(emprunt);

        return emprunt;
    }

    public void retournerDocument(String idDocument) throws DocumentIntrouvableException {
        for (int i = 0; i < emprunts.size(); i++) {
            if (emprunts.get(i).getDocument().getIdentifiant().equals(idDocument)) {
                Document doc = emprunts.get(i).getDocument();
                doc.setDisponible(true);
                emprunts.remove(i);
                return;
            }
        }
        throw new DocumentIntrouvableException("Document avec identifiant " + idDocument + " introuvable ou non emprunté");
    }

    public ArrayList<Emprunt> afficherEmpruntsParUtilisateur(String idUtilisateur) throws UtilisateurIntrouvableException {
        boolean utilisateurExiste = false;
        for (Utilisateur u : gestionUtilisateurs.getElements()) {
            if (u.getIdentifiant().equals(idUtilisateur)) {
                utilisateurExiste = true;
                break;
            }
        }
        if (!utilisateurExiste) {
            throw new UtilisateurIntrouvableException("Utilisateur avec identifiant " + idUtilisateur + " introuvable");
        }

        ArrayList<Emprunt> empruntsUtilisateur = new ArrayList<>();
        for (Emprunt e : emprunts) {
            if (e.getUtilisateur().getIdentifiant().equals(idUtilisateur)) {
                empruntsUtilisateur.add(e);
            }
        }
        return empruntsUtilisateur;
    }

    public ArrayList<Emprunt> afficherTousEmprunts() {
        return new ArrayList<>(emprunts);
    }
}