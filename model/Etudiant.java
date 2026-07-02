
package model;

//Encapsulation

import javax.swing.ImageIcon;

public class Etudiant {
    protected int IDetudiant;
    protected String nom;
    protected String prenom;
    protected String parcours;
    protected String email;
    protected String matricule;
    protected String niveau;
    protected  String Inscrit;
    String oui = "/views/imageIcone/oui.png";
    String non = "/views/imageIcone/non.png";
    
    //Constructeur d'insertion
    public Etudiant(String matricule,String nom,String prenom,String niveau,String parcours ,String email){
        this.nom = nom;
        this.matricule = matricule;
        this.niveau = niveau;
        this.prenom = prenom;
        this.parcours = parcours;
        this.email = email;
    }
     public Etudiant(int id, String matricule,String nom,String prenom,String niveau,String parcours ,String email){
        this.IDetudiant = id;
        this.nom = nom;
        this.matricule = matricule;
        this.niveau = niveau;
        this.prenom = prenom;
        this.parcours = parcours;
        this.email = email;
    }
 //Constructeur d'affichage
    public Etudiant(int id, String matricule,String nom,String prenom,String niveau,String parcours ,String email,String insc){
        this.IDetudiant = id;
        this.nom = nom;
        this.matricule = matricule;
        this.niveau = niveau;
        this.prenom = prenom;
        this.parcours = parcours;
        this.email = email;
        this.Inscrit = insc;
    }

    public Object[] toTableRow() {
        return new Object[]{false, matricule, nom,prenom,niveau, parcours, email,IDetudiant,Inscrit};
    /* String sary = Inscrit.equals("Oui") ? oui : non;
        return new Object[]{false, matricule, nom,prenom,niveau, parcours, email,IDetudiant, new ImageIcon(getClass().getResource(sary))};
    */
    }
    public Object[] toTableRowSout() {
        return new Object[]{false, matricule, nom,prenom,niveau, parcours, email,IDetudiant};
    }
    //Getter
    public int getIdEtudiant(){
        return IDetudiant;
    }
    public String getNom(){
        return nom;
    }
    public String getMatricule(){
        return matricule;
    }
    public String getNiveau(){
        return niveau;
    }
    public String getPrenom(){
        return prenom;
    }
    public String getParcours(){
        return parcours;
    }
    public String getEmail(){
        return email;
    }
    
    
    //Setter
    public void setIdEtudiant(int id){
        this.IDetudiant = id;
    }
    public void setNom(String nom){
        this.nom = nom ;
    }
    public void setMatricule(String matricule){
        this.matricule = matricule ;
    }
    public void setNiveau(String niveau){
        this.niveau = niveau ;
    }
    public void setParcours(String parcours){
        this.parcours = parcours ;
    }
    public void setEmail(String email){
        this.email = email ;
    }
    public void setPrenom(String prenom){
        this.prenom = prenom ;
    }
}
