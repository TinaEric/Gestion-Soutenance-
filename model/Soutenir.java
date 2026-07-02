
package model;

import java.time.LocalDate;


public class Soutenir {
    private int idOrg;
    private String annee_Univ;
    private Integer note;
    private String president;
    private String matricule;
    private String examinateur;
    private String rapporteur_int;
    private String rapporteur_ext;
    private LocalDate  date_sout;
    
    //contructeur pour recuperation
    public Soutenir(int Note,int IdOrg,String Matricule,String Annee_Univ,String President ,String Examinateur,String rapporteur_int,String rapporteur_ext,LocalDate dateSout) {
        this.annee_Univ = Annee_Univ;
        this.date_sout = dateSout;
        this.examinateur = Examinateur;
        this.idOrg = IdOrg;
        this.matricule = Matricule;
        this.president = President;
        this.rapporteur_ext = rapporteur_ext;
        this.rapporteur_int = rapporteur_int;
        this.note = Note;
    }
    //contructeur pour ajoute à s'inscrire
    public Soutenir(int IdOrg,String Matricule,String Annee_Univ,String President ,String Examinateur,String rapporteur_int,String rapporteur_ext,LocalDate dateSout) {
        this.annee_Univ = Annee_Univ;
        this.date_sout = dateSout;
        this.examinateur = Examinateur;
        this.idOrg = IdOrg;
        this.matricule = Matricule;
        this.president = President;
        this.rapporteur_ext = rapporteur_ext;
        this.rapporteur_int = rapporteur_int;
    }

    //Getter
    public int getIdOrg(){
        return idOrg;
    }
    public String getMatricule(){
        return matricule;
    }
    public String getAnneeUniv(){
        return annee_Univ;
    }
    public String getPresident(){
        return president;
    }
    public String getRapportExt(){
        return rapporteur_ext;
    }
    public String getRapportInt(){
        return rapporteur_int;
    }
    public String getExaminateur(){
        return examinateur;
    }
    public Integer getNote(){
        return note;
    }
    public LocalDate getDateSout(){
        return date_sout;
    }
    
    //Setter
     public void setIdOrg(int IdOrg){
        this.idOrg = IdOrg;
    }
    public void setMatricule(String Matricule){
        this.matricule = Matricule;
    }
    public void setAnneeUniv(String AnneUniv){
        this.annee_Univ = AnneUniv;
    }
    public void setPresident(String President){
        this.president = President;
    }
    public void setRapportExt(String RappExt){
        this.rapporteur_ext = RappExt;
    }
    public void setRapportInt(String RappInt){
        this.rapporteur_int = RappInt;
    }
    public void setExaminateur(String Examinateur){
        this.examinateur = Examinateur;
    }
    public void setNote(int Note){
        this.note = Note;
    }
    public void setDateSout(LocalDate DateSout){
        this.date_sout = DateSout;
    }
    
}
