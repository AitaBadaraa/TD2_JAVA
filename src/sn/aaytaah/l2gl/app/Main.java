package sn.aaytaah.l2gl.app;

import sn.aaytaah.l2gl.app.model.Etudiant;
import sn.aaytaah.l2gl.app.model.Module;
import sn.aaytaah.l2gl.app.model.Note;

public class Main {

       public static void Main(String[] args) {
        System.out.println("TD2 OK - Java fonctionne");
        // Etudiant e1 = new Etudiant("E001", "Aïta Mbengue Sy");
        // Etudiant e2 = new Etudiant("E002", "Cheikh Diop");

        // // Appel de la méthode afficher()
        // e1.afficher();
        // e2.afficher();

        // Module avec 3 paramètres
        Module m1 = new Module("MAT101", "Mathématiques", 3.0);
        m1.afficher();

        // Module avec 2 paramètres 
        Module m2 = new Module("PHY101", "Physique");
        m2.afficher();

        // Étudiant avec 2 paramètres
        Etudiant e1 = new Etudiant("2021001", "Aïta");
        e1.afficher();

        // Étudiant avec 1 paramètre 
        Etudiant e2 = new Etudiant("2021002");
        e2.afficher();


        
        try {
            Module m3 = new Module("CHE101", "Chimie", 0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Erreur détectée : " + ex.getMessage());
        }

        // Note valide
        Note n1 = new Note(e1, m1, 15);
        n1.afficher();

        // Note invalide
        try {
            Note n2 = new Note(e1, m1, 25); // > 20
        } catch (IllegalArgumentException ex) {
            System.out.println("Erreur détectée : " + ex.getMessage());
        }
        
    }
}


