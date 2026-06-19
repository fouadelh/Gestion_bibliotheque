package ma.ensate.bibliotheque.models;

public class Etudiant extends Utilisateur {
    private String filiere;
    private String niveau;

    public Etudiant(String identifiant, String nom, String email, String filiere, String niveau) {
        super(identifiant, nom, email);
        this.filiere = filiere;
        this.niveau = niveau;
    }

    public String getFiliere() { return filiere; }
    public String getNiveau() { return niveau; }

    @Override
    public String toString() {
        return "Etudiant{" + "filiere='" + filiere + "', niveau='" + niveau + "'} " + super.toString();
    }
}