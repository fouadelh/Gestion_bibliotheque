package ma.ensate.bibliotheque.models;

public abstract class Document {
    protected String identifiant;
    protected String titre;
    protected String auteur;
    protected int anneePublication;
    protected boolean disponible;

    public Document(String identifiant, String titre, String auteur, int anneePublication) {
        this.identifiant = identifiant;
        this.titre = titre;
        this.auteur = auteur;
        this.anneePublication = anneePublication;
        this.disponible = true;
    }

    public String getIdentifiant() { return identifiant; }
    public String getTitre() { return titre; }
    public String getAuteur() { return auteur; }
    public int getAnneePublication() { return anneePublication; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return "Document{" + "identifiant='" + identifiant + "', titre='" + titre + "', auteur='" + auteur + "', anneePublication=" + anneePublication + ", disponible=" + disponible + "}";
    }
}