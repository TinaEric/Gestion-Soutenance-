
package model.DB_CRUD;

import java.sql.*;
import java.util.ArrayList;
import model.Organisme;
import java.util.List;

public class OrganismeDB {
     
    public boolean estConnecter(){
        return DBConnexion.testConnection();
    }
        
    public int selectID(String Design){
        int eff = 0;
        String sql = "SELECT idOrg FROM organisme Where design = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, Design);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                eff = rs.getInt("len");
            }
            return eff;
        }catch(SQLException ex){
            return 0;
        }
    }    
    public String selectDesign(){
        String design = "";
        String sql = "SELECT design FROM organisme";
        try(Connection conn = DBConnexion.getConnection();
            Statement stmt = conn.createStatement()){
            ResultSet rs = stmt.executeQuery(sql);    
            if (rs.next()){
                design = rs.getString("design");
            }
            return design;
        }catch(SQLException ex){
            return "<Aucun Organisme>";
        }
    }
    
    public int effectif(){
        int eff = 0;
        String sql = "SELECT COUNT(*) As len FROM organisme";
        try(Connection conn = DBConnexion.getConnection();
            Statement stmt = conn.createStatement()){
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()){
                eff = rs.getInt("len");
            }
            return eff;
        }catch(SQLException ex){
            return 0;
        }
    }
    
    //SELECT : verifier si existe => appeler dans controller
    public boolean siOrganismeExiste(String design){
        String sql = "SELECT COUNT(*) FROM organisme WHERE design LIKE ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String nomP = "%" + design + "%";
            ps.setString(1, nomP);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //CREATE: ajouter nouveau
    public boolean  ajouterOrganisme(Organisme e){

        String sql = "INSERT INTO organisme(design,lieu) VALUES(?,?)";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, e.getDesign());
            ps.setString(2, e.getLieu());
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
     //UPDATE: modifier un Enregistrement
    public boolean modifierOrganisme(Organisme e){
         String sql = "UPDATE organisme SET design = ?,lieu = ? WHERE idOrg = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, e.getDesign());
            ps.setString(2, e.getLieu());
            ps.setInt(3, e.getIdOrg());
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //DELETE: suppression par ID
    public boolean supprimerOrganisme(int id){
        //if (!SiExiste(matricule)) return false;
        
        String sql = "DELETE FROM organisme WHERE idOrg = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
     
    //DELETE : supprimer tous
    public boolean supprimerTousOrganisme(){
        String sql = "DELETE FROM organisme";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //SELECT : afficher tous organisme
    public List<Organisme> afficherOrganisme(){
        List<Organisme> liste = new ArrayList();
        String sql = "SELECT * FROM organisme";
        
        try(Connection conn = DBConnexion.getConnection();
            Statement stmt = conn.createStatement()){
            ResultSet rs = stmt.executeQuery(sql);
            
            while(rs.next()){
                Organisme e = new Organisme(
                    rs.getInt("idOrg"),
                    rs.getString("design"),
                    rs.getString("lieu")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    
    //SELECT : affichage à partir du recherche
    public List<Organisme> rechercheOrganisme(String motCle){
        List<Organisme> liste = new ArrayList();
        String sql = "SELECT * FROM organisme WHERE design LIKE ? OR lieu LIKE ?";
        
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String mot = "%" + motCle + "%";
            ps.setString(1, mot);
            ps.setString(2, mot);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Organisme e = new Organisme(
                    rs.getInt("idOrg"),
                    rs.getString("design"),
                    rs.getString("lieu")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
}
