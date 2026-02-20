package sn.bomou.l2gl.model;

public class Module {
    //code, libelle, coefficient
    private String code;
    private String libelle;
    private double coefficient;

    //Constructeur principal
    public Module(String code,String libelle, double coefficient){
        if (code.isBlank()){
            throw new IllegalArgumentException("Code invalide");
        }
        if (libelle.isBlank()){
            throw new IllegalArgumentException("Libelle invalide");
        }
        if (coefficient<=0){
            throw new IllegalArgumentException("Coefficient invalide il doit etre >0");
        }
        this.code =code;
        this.libelle =libelle;
        this.coefficient =coefficient;
    }
    //Constructeur surcharge
    public Module(String code, String libelle){
        this(code,libelle,1.0);
    }
    public void afficher(){
        System.out.println( "Code : " +code+ " - Libelle: " +libelle+ " - Coefficient: " +coefficient);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public double getCoefficient() {
        return coefficient;
    }

    public void setCoefficient(double coefficient) {
        this.coefficient = coefficient;
    }

    @Override
    public String toString() {
        return "Module{code=" + code + ", libelle=" + libelle + ", coefficient=" + coefficient + "}";
    }
}
