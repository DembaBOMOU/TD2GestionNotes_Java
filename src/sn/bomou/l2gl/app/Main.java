package sn.bomou.l2gl.app;
import sn.bomou.l2gl.model.Etudiant;
import sn.bomou.l2gl.model.Module;
import sn.bomou.l2gl.model.Note;

public class Main {
    public static void main(String[] args) {
        System.out.println("TD2 OK - Java fonctionne");

        Etudiant etudiant1 = new Etudiant("ABCD" , "Demba");
        etudiant1.afficher();
        Etudiant etudiant2 = new Etudiant("EFGH" , "Elimane");
        etudiant2.afficher();

         //test de l'erreur execption
        //Etudiant etudiant3 = new Etudiant("EFGH", "");
        //etudiant3.afficher();

        //Test avec un seul paramettre avec le constructeur surchargé
        Etudiant etudiant3 = new Etudiant("XX");
        etudiant3.afficher();

        // Module avec constructeur complet
        Module m1 = new Module("INF101", "Programmation Java", 3.0);
        m1.afficher();

        // Module avec constructeur surchargé
        Module m2 = new Module("MAT101", "Mathématiques");
        m2.afficher();

        //Note
        Etudiant e = new Etudiant("ET100", "Awa");
        Module m = new Module("INF201", "POO", 2.0);

        // Note valide
        Note n1 = new Note(e, m, 15);
        System.out.println("Points : " + n1.points());

        // Note invalide (doit lever exception)
        //Note n2 = new Note(e, m, 25);


        //apres redefinition
        Etudiant e1 = new Etudiant("2026-001", "Awa");
        Etudiant e2 = new Etudiant("2026-002");

        Module md = new Module("JAVA", "Programmation Java", 2.0);

        Note n = new Note(e1, md, 17.5);

        // Affichage des objets
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(md);
        System.out.println(n);

        // ✅ Bilan final
        System.out.println(
                "BILAN TD2: Etudiants créés: " + Etudiant.getCompteur() + " Dernière note: "
                        + n.getValeur() + "/20" + " Points (coeff): " + n.points()
        );
    }
}

