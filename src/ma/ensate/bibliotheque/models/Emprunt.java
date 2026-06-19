package ma.ensate.bibliotheque.models;

import java.time.LocalDate;

public class Emprunt {
    private Utilisateur utilisateur;
    private Document document;
    private LocalDate dateEmprunt;
    private LocalDate dateRetourPrevue;

    public Emprunt(Utilisateur utilisateur, Document document, LocalDate dateEmprunt, LocalDate dateRetourPrevue) {
        this.utilisateur = utilisateur;
        this.document = document;
        this.dateEmprunt = dateEmprunt;
        this.dateRetourPrevue = dateRetourPrevue;
    }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public Document getDocument() { return document; }
    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public LocalDate getDateRetourPrevue() { return dateRetourPrevue; }

    @Override
    public String toString() {
        return "Emprunt{" + "utilisateur=" + utilisateur.getNom() + ", document=" + document.getTitre() + ", dateEmprunt=" + dateEmprunt + ", dateRetourPrevue=" + dateRetourPrevue + "}";
    }
}