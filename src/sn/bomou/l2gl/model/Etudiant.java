package sn.bomou.l2gl.model;

public class Etudiant {
    private static int compteur = 0; // compteur global

    private String matricule;
    private String nom;

    //constructeur principal
    public Etudiant(String matricule, String nom) {
        if(matricule == null || matricule.isBlank()){
            throw new IllegalArgumentException("Matricule invalide");
        }
        if(nom == null || nom.isBlank()){
            throw new IllegalArgumentException("Nom invalide");
        }
        this.matricule = matricule;
        this.nom = nom;
        compteur++; // incrémentation
    }

    public String getMatricule() {
        return matricule;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if(nom == null || nom.isBlank()){
            throw new IllegalArgumentException("Nom invalide");
        }
        this.nom = nom;
    }

    public static int getCompteur() {
        return compteur;
    }
    //constructeur surchargé
    public Etudiant(String matricule){
        this(matricule, "Inconnu");
    }

    public void afficher(){
        System.out.println( "matricule :" + matricule + " - nom: " + nom);
    }

    @Override
    public String toString() {
        return "Etudiant{matricule=" + matricule + ", nom=" + nom + "}";
    }


}






