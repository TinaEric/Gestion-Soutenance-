
package model;

public class EtudiantSoutenus extends Etudiant{
    
    private String Examinateur;
    private String President;
    private String Externe;
    private String Interne;
    
    public EtudiantSoutenus(String matricule,String nom,String prenom,String parcours ,String niveau,String email,String exam,String president,String externe,String interne ) {
        super(matricule, nom, prenom, parcours, niveau, email);
        this.Examinateur = exam;
        this.Externe = externe;
        this.Interne = interne;
        this.President = president;
    }
    
    
}
