
package model;


public class Organisme {
    private int idOrg;
    private String design;
    private String lieu;
    
    //Constructeur pour la recuperation
    public Organisme(int IdOrg,String Design,String Lieu){
        this.idOrg = IdOrg;
        this.design = Design;
        this.lieu = Lieu;
    }
    //Constructeur pour l'ajoute
    public Organisme(String Design,String Lieu){
        this.design = Design;
        this.lieu = Lieu;
    }
    public Object[] toTableRow() {
        return new Object[]{false, idOrg, design,lieu};
    }
    
    //Getter
    public int getIdOrg(){
        return idOrg;
    }
    public String getDesign(){
        return design;
    }
    public String getLieu(){
        return lieu;
    }

    @Override
    public String toString() {
        return design;
    }
    
    
    
    //Setter
    public  void setIdOrg(int IdOrg){
        this.idOrg = IdOrg;
    }
    public void setDesign(String Design){
        this.design = Design;
    }
    public void setLieu(String Lieu){
        this.lieu = Lieu;
    }
}
