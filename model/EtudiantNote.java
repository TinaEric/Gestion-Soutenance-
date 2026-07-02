
package model;

//Heritage de la Classe Etudiant
public class EtudiantNote extends Etudiant{
    private Integer Note;

    //Constructeur
    public EtudiantNote(String matricule,String nom,String prenom,String parcours ,String niveau,String email,int note) {
        super(matricule, nom, prenom, parcours, niveau, email);
        this.Note = note;
    }
    
    public int getNote(){
        return Note;
    }
    public void setNote(int noty){
        this.Note = noty;
    }
    @Override
     public Object[] toTableRow() {
        return new Object[]{false, matricule, nom + " " + prenom,Note};
    }
}
