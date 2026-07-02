
package model.DB_CRUD;

import java.sql.*;
import java.util.ArrayList;
import model.Professeur;
import java.util.List;

public class ProfesseurDB {
    
    public boolean estConnecter(){
        return DBConnexion.testConnection();
    }
       
    public int effectif(){
        int eff = 0;
        String sql = "SELECT COUNT(*) As len FROM professeur";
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
    
    //SELECT: generer un id suivant => appeler dans le controller
    public String IdSuivant(){
        String idSuivant = "";
        String sql = "SELECT idProf FROM professeur ORDER BY idProf DESC LIMIT 1";
        try(Connection conn = DBConnexion.getConnection();
            Statement ps = conn.createStatement()){  
            ResultSet rs = ps.executeQuery(sql);
            int idPrecedent;
            String result;
            if (rs.next()){
                result = rs.getString("idProf").replaceAll("\\D+","");//supprimer tout ce qui n'est pas un chiffre
                idPrecedent = Integer.parseInt(result);
            }else{
                idPrecedent = 0;
            }
            idSuivant = "PROF" + String.format("%04d", idPrecedent + 1);
            
        }catch(SQLException ex){
            System.err.println("Errreur SQL: " + ex.getMessage());
        }
        return idSuivant;
    }
    
    //SELECT : verifier si existe => appeler dans controller
    public boolean siProfExiste(String nom , String prenom){
        String sql = "SELECT COUNT(*) FROM professeur WHERE nomProf LIKE ? AND prenomProf LIKE ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String nomP = "%" + nom + "%";
            String prenomP =  "%" + prenom + "%";
            ps.setString(1, nomP);
            ps.setString(2, prenomP);
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //CREATE: ajouter nouveau
    public boolean  ajouterProfesseur(Professeur e){
        String sql = "INSERT INTO professeur(idProf,nomProf,prenomProf,civilite,grade,nomcomplet) VALUES(?,?,?,?,?,?)";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String nom = e.getNom()+ " " + e.getPrenom();
            ps.setString(1,IdSuivant() );
            ps.setString(2, e.getNom());
            ps.setString(3, e.getPrenom());
            ps.setString(4, e.getCivilite());
            ps.setString(5, e.getGrage());
            ps.setString(6, nom);
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //UPDATE: modifier un Enregistrement
    public boolean modifierProfesseur(Professeur e){
         String sql = "UPDATE professeur SET nomProf = ?,prenomProf = ?,civilite = ?,grade = ?,nomcomplet = ? WHERE idProf = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String nom = e.getNom() + " " + e.getPrenom();
            ps.setString(1, e.getNom());
            ps.setString(2, e.getPrenom());
            ps.setString(3, e.getCivilite());
            ps.setString(4, e.getGrage());
             ps.setString(5, nom);
            ps.setString(6, e.getIdProf());
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //DELETE: suppression par ID
    public boolean supprimerProfesseur(String id){
        //if (!SiExiste(matricule)) return false;
        
        String sql = "DELETE FROM professeur WHERE idProf = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //DELETE : supprimer tous
    public boolean supprimerTousProfesseur(){
        String sql = "DELETE FROM professeur";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //SELECT : afficher tous professeur
    public List<Professeur> afficherProfesseur(){
        List<Professeur> liste = new ArrayList();
        String sql = "SELECT * FROM professeur";
        
        try(Connection conn = DBConnexion.getConnection();
            Statement stmt = conn.createStatement()){
            
            ResultSet rs = stmt.executeQuery(sql);
            
            while(rs.next()){
                Professeur e = new Professeur(
                    rs.getString("idProf"),
                    rs.getString("nomProf"),
                    rs.getString("prenomProf"),
                    rs.getString("civilite"),
                    rs.getString("grade")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
           return null;
        }
        return liste;
    }
    
    //SELECT : affichage à partir recherche
    public List<Professeur> rechercheProfesseur(String motCle){
        List<Professeur> liste = new ArrayList();
        String sql = "SELECT * FROM professeur WHERE nomProf LIKE ? OR prenomProf LIKE ?";
        
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            String mot = "%" + motCle + "%";
            ps.setString(1, mot);
            ps.setString(2, mot);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Professeur e = new Professeur(
                    rs.getString("idProf"),
                    rs.getString("nomProf"),
                    rs.getString("prenomProf"),
                    rs.getString("civilite"),
                    rs.getString("grade")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
}
