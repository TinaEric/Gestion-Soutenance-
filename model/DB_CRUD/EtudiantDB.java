
package model.DB_CRUD;

import java.sql.*;
import java.util.ArrayList;
import model.Etudiant;
import java.util.List;
import model.Soutenir;

//CRUD pour la table Etudiant 
public class EtudiantDB {
   
    public boolean estConnecter(){
        return DBConnexion.testConnection();
    }
    public int nbrEtudiant(){
        int eff = 0;
        String sql = "SELECT COUNT(*) As len FROM etudiant";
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
    public int effectif(String niveau){
            int eff = 0;
        String sql = "SELECT COUNT(*) As len FROM etudiant WHERE niveau = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                eff = rs.getInt("len");
            }
            return eff;
        }catch(SQLException ex){
            return 0;
        }
    }
    //SELECT : verifier si existe
    public boolean SiEtudiantExiste(String id){
        String sql = "SELECT COUNT(*) FROM etudiant WHERE matricule = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //CREATE: ajouter nouveau
    public boolean  ajouterEtudiant(Etudiant e){

        String sql = "INSERT INTO etudiant(matricule,nom,prenom,niveau,parcours,adresse_email) VALUES(?,?,?,?,?,?)";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, e.getMatricule());
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getNiveau());
            ps.setString(5, e.getParcours());
            ps.setString(6, e.getEmail());
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //UPDATE: modifier un Enregistrement
    public boolean modifierEtudiant(Etudiant e){
         String sql = "UPDATE etudiant SET  nom = ?,prenom = ?,parcours = ?,niveau = ?,adresse_email = ?, matricule = ? WHERE IDetudiant = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getParcours());
            ps.setString(4, e.getNiveau());
            ps.setString(5, e.getEmail());
            ps.setString(6, e.getMatricule());
            ps.setInt(7, e.getIdEtudiant());
            return ps.executeUpdate() > 0;
            
        }catch(SQLException ex){
            System.out.println("Update: " + ex.getMessage());
            return false;
        }
    }
    
    //DELETE: suppression par ID
    public boolean supprimerEtudiant(String matricule){
        //if (!SiExiste(matricule)) return false;
        
        String sql = "DELETE FROM etudiant WHERE matricule = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            ps.setString(1, matricule);
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //DELETE : supprimer tous
    public boolean supprimerTousEtudiant(){
        String sql = "DELETE FROM etudiant";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    private boolean OuiNon(String id){
        String sql = "SELECT COUNT(*) FROM soutenir WHERE matricule = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, id);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    //SELECT : afficher tous etudiant
    public List<Etudiant> afficherTousEtudiant(String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT IDetudiant,matricule,nom,prenom,niveau,parcours,adresse_email FROM etudiant WHERE niveau = ?";
        
        try(Connection conn = DBConnexion.getConnection();
           PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getInt("IDetudiant"),
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("niveau"),
                    rs.getString("parcours"),
                    rs.getString("adresse_email"),
                    OuiNon(rs.getString("matricule")) ? "Oui" : "Non"
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    
    //SELECT : affichage à partir recherche
    public List<Etudiant> rechercheEtudiant(String motCle ,String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT * FROM etudiant WHERE (matricule LIKE ? OR nom LIKE ? OR prenom LIKE ?) AND niveau = ?";
        
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String mot = "%" + motCle + "%";
            ps.setString(1, mot);
            ps.setString(2, mot);
            ps.setString(3, mot);
            ps.setString(4, niveau);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getInt("IDetudiant"),
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("niveau"),
                    rs.getString("parcours"),
                    rs.getString("adresse_email"),
                    OuiNon(rs.getString("matricule")) ? "Oui" : "Non"
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    public Etudiant ParMatricule(String matricule){
        String sql = "SELECT * FROM etudiant WHERE matricule = ?";
        Etudiant sout = null;
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, matricule);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                 sout = new Etudiant(
                    rs.getInt("IDetudiant"),
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("niveau"),
                    rs.getString("parcours"),
                    rs.getString("adresse_email"),
                    OuiNon(rs.getString("matricule")) ? "Oui" : "Non"
                );
                
            }
            
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return sout;
    }
}
