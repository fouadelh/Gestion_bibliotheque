package ma.ensate.bibliotheque.models;

public abstract class Utilisateur {
    protected String identifiant;
    protected String nom;
    protected String email;

    public Utilisateur(String identifiant, String nom, String email) {
        this.identifiant = identifiant;
        this.nom = nom;
        this.email = email;
    }

    public String getIdentifiant() { return identifiant; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Utilisateur{" + "identifiant='" + identifiant + "', nom='" + nom + "', email='" + email + "'}";
    }
}