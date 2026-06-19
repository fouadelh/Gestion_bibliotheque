package ma.ensate.bibliotheque.models;

public class Livre extends Document {
    private int nombrePages;
    private String genre;

    public Livre(String identifiant, String titre, String auteur, int anneePublication, int nombrePages, String genre) {
        super(identifiant, titre, auteur, anneePublication);
        this.nombrePages = nombrePages;
        this.genre = genre;
    }

    public int getNombrePages() { return nombrePages; }
    public String getGenre() { return genre; }

    @Override
    public String toString() {
        return "Livre{" + "genre='" + genre + "', nombrePages=" + nombrePages + "} " + super.toString();
    }
}