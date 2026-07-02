
package model;


public class Professeur {
    private String nom;
    private String prenom;
    private String idProf;
    private String civilite;
    private String grade;

    //Constructeur pour recuperation
    public Professeur(String idProf,String nom,String prenom,String civilite ,String grade) {
        this.nom = nom;
        this.idProf = idProf;
        this.civilite = civilite;
        this.prenom = prenom;
        this.grade = grade;

    } 
    //Contructeur pour l'ajoute
    public Professeur(String nom,String prenom,String civilite ,String grade) {
        this.nom = nom;
        this.civilite = civilite;
        this.prenom = prenom;
        this.grade = grade;

    }
   public Object[] toTableRow() {
        return new Object[]{false, idProf, nom,prenom,civilite,grade};
    }
    
    //Getter
    public String getNom(){
        return nom;
    }
    public String getIdProf(){
        return idProf;
    }
    public String getGrage(){
        return grade;
    }
    public String getPrenom(){
        return prenom;
    }
    public String getCivilite(){
        return civilite;
    }
    public String getNomProf(){
        return nom+"  "+prenom;
    }
    
    //Setter
     public void setNom(String Nom){
       this.nom = Nom;
    }
    public void setIdProf(String IdProf){
        this.idProf = IdProf;
    }
    public void setGrage(String Grade){
        this.grade = Grade;
    }
    public void setPrenom(String Prenom){
        this.prenom = Prenom;
    }
    public void setCivilite(String Civilite){
        this.civilite = Civilite;
    }

    
}
