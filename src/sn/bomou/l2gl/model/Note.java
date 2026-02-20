package sn.bomou.l2gl.model;


public class Note {

    private Module module;
    private Etudiant etudiant;
    private double valeur;

    public Module getModule() {
        return module;
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0 || valeur > 20) {
            throw new IllegalArgumentException("Valeur de note invalide");
        }
        this.valeur = valeur;
    }

    public Note(Etudiant e, Module m, double valeur){
        //this(e,m,valeur);
        this.etudiant=e;
        this.module=m;
        this.valeur=valeur;

        if(e == null){
            throw new IllegalArgumentException("Etudiant invalid");
        }
        if(m == null){
            throw new IllegalArgumentException("Module invalid");
        }
        if(valeur < 0 || valeur > 20){
            throw new IllegalArgumentException("Valeur invalid");
        }


    }
    public double points(){
        return valeur * module.getCoefficient();
    }

    @Override
    public String toString() {
        return "Note{etudiant=" + etudiant.getMatricule() + ", module=" + module.getCode() +
                ", valeur=" + valeur + ", points=" + points() + "}";
    }
}

