
package model;

import java.util.List;

public class ResultatRecherhe {
    public List<Etudiant> liste;
    public int total;
    public ResultatRecherhe(List<Etudiant> listes,int total){
        this.liste = listes;
        this.total = total;
    }
        
    
}
