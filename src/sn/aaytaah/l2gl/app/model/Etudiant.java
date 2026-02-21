package sn.aaytaah.l2gl.app.model;

public class Etudiant {
    String matricule;
    String nom;

    // Constructeur
    // public Etudiant(String matricule, String nom) {
    // this.matricule = matricule;
    // this.nom = nom;
    // }

    // // Méthode afficher()
    // public void afficher() {
    // System.out.println(matricule + " - " + nom);
    // }
    //isBlank verifie si c'est vide ou il ne contient que des espaces
    public Etudiant(String matricule, String nom) {
        if (matricule == null || matricule.isBlank()) {
            throw new IllegalArgumentException("Le matricule ne peut pas être vide.");
        }
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        }
        this.matricule = matricule;
        this.nom = nom;
    }
    // this() appelle le constructeur
    // Constructeur surchargé avec 1 paramètre
    public Etudiant(String matricule) {
        this(matricule, "Inconnu"); // réutilise le constructeur principal
    }


    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        }
        this.nom = nom;
    }

    public void afficher() {
        System.out.println("Matricule: " + matricule + ", Nom: " + nom);
    }

    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + nom + "}";
    }
}
