package sn.aaytaah.l2gl.app.model;

public class Module {

    private String code;
    private String libelle;
    private double coefficient;


    public Module(String code, String libelle, double coefficient) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Le code du module ne peut pas être vide.");
        }
        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Le libellé du module ne peut pas être vide.");
        }
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit être supérieur à 0.");
        }
        this.code = code;
        this.libelle = libelle;
        this.coefficient = coefficient;
    }

    public Module(String code, String libelle) {
        this(code, libelle, 1.0);
    }


    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public void setLibelle(String libelle) {
        if (libelle == null || libelle.isBlank()) {
            throw new IllegalArgumentException("Le libellé du module ne peut pas être vide.");
        }
        this.libelle = libelle;
    }

    public void setCoefficient(double coefficient) {
        if (coefficient <= 0) {
            throw new IllegalArgumentException("Le coefficient doit être supérieur à 0.");
        }
        this.coefficient = coefficient;
    }

    public void afficher() {
        System.out.println("Code: " + code + ", Libellé: " + libelle + ", Coefficient: " + coefficient);
    }

    @Override
    public String toString() {
        return "Module{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
    }
}
