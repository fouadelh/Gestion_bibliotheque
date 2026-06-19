package ma.ensate.bibliotheque.models;

public class Magazine extends Document {
    private int numeroEdition;
    private String moisPublication;

    public Magazine(String identifiant, String titre, String auteur, int anneePublication, int numeroEdition, String moisPublication) {
        super(identifiant, titre, auteur, anneePublication);
        this.numeroEdition = numeroEdition;
        this.moisPublication = moisPublication;
    }

    public int getNumeroEdition() { return numeroEdition; }
    public String getMoisPublication() { return moisPublication; }

    @Override
    public String toString() {
        return "Magazine{" + "numeroEdition=" + numeroEdition + ", moisPublication='" + moisPublication + "'} " + super.toString();
    }
}