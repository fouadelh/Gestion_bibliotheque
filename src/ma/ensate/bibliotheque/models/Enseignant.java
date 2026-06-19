package ma.ensate.bibliotheque.models;

public class Enseignant extends Utilisateur {
    private String departement;
    private String specialite;

    public Enseignant(String identifiant, String nom, String email, String departement, String specialite) {
        super(identifiant, nom, email);
        this.departement = departement;
        this.specialite = specialite;
    }

    public String getDepartement() { return departement; }
    public String getSpecialite() { return specialite; }

    @Override
    public String toString() {
        return "Enseignant{" + "departement='" + departement + "', specialite='" + specialite + "'} " + super.toString();
    }
}