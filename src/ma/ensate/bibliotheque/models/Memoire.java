package ma.ensate.bibliotheque.models;

public class Memoire extends Document {
    private String niveau;
    private String encadrant;

    public Memoire(String identifiant, String titre, String auteur, int anneePublication, String niveau, String encadrant) {
        super(identifiant, titre, auteur, anneePublication);
        this.niveau = niveau;
        this.encadrant = encadrant;
    }

    public String getNiveau() { return niveau; }
    public String getEncadrant() { return encadrant; }

    @Override
    public String toString() {
        return "Memoire{" + "niveau='" + niveau + "', encadrant='" + encadrant + "'} " + super.toString();
    }
}