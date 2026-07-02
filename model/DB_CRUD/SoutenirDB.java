
package model.DB_CRUD;

import java.awt.Desktop;
import java.io.File;
import java.sql.*;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import model.Soutenir;
import java.util.*;
import java.time.LocalDate;
import model.Etudiant;
import model.EtudiantNote;

//CRUD pour la table Soutenir 
public class SoutenirDB {
   
    public boolean estConnecter(){
        return DBConnexion.testConnection();
    }
    
     //SELECT : verifier si deja dans la liste 
    public boolean SiEtudianDanstListe(Soutenir s){
        String sql = "SELECT COUNT(*) FROM soutenir WHERE matricule = ? AND annee_univ = ? ";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, s.getMatricule());
            ps.setString(2, s.getAnneeUniv());
            ResultSet rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //CREATE: ajouter nouveau à s'inscrire
    public boolean  ajouterEtudiantSoutenir(Soutenir e){
        String sql = "INSERT INTO soutenir(matricule,idOrg,annee_univ,president,"
                + "examinateur,rapporteur_int,rapporteur_ext,date_sout) VALUES(?,?,?,?,?,?,?,?)";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            Date daty = Date.valueOf(e.getDateSout());
            ps.setString(1, e.getMatricule());
            ps.setInt(2, e.getIdOrg());
            ps.setString(3, e.getAnneeUniv());
            ps.setString(4, e.getPresident());
            ps.setString(5, e.getExaminateur());
            ps.setString(6, e.getRapportInt());
            ps.setString(7, e.getRapportExt());
            ps.setDate(8, daty);
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            System.out.println("Loza =>  " + ex.getMessage());
            return false;
        }
    }
    
    //UPDATE: "TSY MIKITIKA NOTY" modifier soutenance nom effectuer  ===== EtudiantNonEffectuerSoutenance
    public boolean modifierInfosNonSoutenus(Soutenir e){
         String sql = "UPDATE soutenir SET idOrg = ?, president = ?,examinateur = ?,"
                 + "rapporteur_int = ?,rapporteur_ext = ?,date_sout = ? "
                 + "WHERE matricule = ? AND annee_univ = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            Date daty = Date.valueOf(e.getDateSout());
            ps.setInt(1, e.getIdOrg());
            ps.setString(2, e.getPresident());
            ps.setString(3, e.getExaminateur());
            ps.setString(4, e.getRapportInt());
            ps.setString(5, e.getRapportExt());
            ps.setDate(6, daty);
            ps.setString(7, e.getMatricule());
            ps.setString(8, e.getAnneeUniv());
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //UPDATE: "TSY MIKITIKA NOTY" modifier tous les champs des soutenances terminer <=====> EtudiantEffectuerSoutenance
    public boolean modifierInfosSoutenus(Soutenir e){
         String sql = "UPDATE soutenir SET idOrg = ?, president = ?,examinateur = ?,"
                 + "rapporteur_int = ?,rapporteur_ext = ?,date_sout = ? ,note = ? "
                 + "WHERE matricule = ? AND annee_univ = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            Date daty = Date.valueOf(e.getDateSout());
            ps.setInt(1, e.getIdOrg());
            ps.setString(2, e.getPresident());
            ps.setString(3, e.getExaminateur());
            ps.setString(4, e.getRapportInt());
            ps.setString(5, e.getRapportExt());
            ps.setDate(6, daty);
            ps.setInt(7, e.getNote());
            ps.setString(8, e.getMatricule());
            ps.setString(9, e.getAnneeUniv());
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    //UPDATE: "MAMETAKE NOTE" Deliberation et/ou modification des entrées deja terminé   + procesVerbale dans controller
    //Mila verifier-na oe aujourd'hui le date de soutenance vo afaka mi appeler an ty fonction ity
    public boolean Deliberation(Soutenir e){
         String sql = "UPDATE soutenir SET note = ? WHERE matricule = ? "
                 + "AND annee_univ = ? AND note IS NULL";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setInt(1, e.getNote());
            ps.setString(2, e.getMatricule());
            ps.setString(3, e.getAnneeUniv());
            
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
    //DELETE: suppression par ID dans la table soutenance
    public boolean supprimerEtudiantSoutenance(String matricule,String Annee){
        String sql = "DELETE FROM soutenir WHERE matricule = ? AND annee_univ = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){  
            ps.setString(1, matricule);
            ps.setString(2, Annee);
            return ps.executeUpdate() > 0;
        }catch(SQLException ex){
            return false;
        }
    }
    
     //SELECT : afficher tous etudiant non inscrit par niveau
    public int nbrEtudiantNonInscrit(String niveau){
        int nbr = 0;
        String sql = "SELECT COUNT(*) As effectif FROM etudiant "
                + "WHERE matricule NOT IN (SELECT matricule FROM soutenir) "
                + "AND niveau = ? ";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) nbr = rs.getInt("effectif");
            
        }catch(SQLException ex){
            return 0;
        }
        return nbr;
    }
    
    public Soutenir ParMatricule(String matricule){
        String sql = "SELECT * FROM soutenir WHERE matricule = ?";
        Soutenir sout = null;
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, matricule);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()){
                 sout = new Soutenir(
                    rs.getInt("idOrg"),
                    rs.getString("matricule"),
                    rs.getString("annee_univ"),
                    rs.getString("president"),
                    rs.getString("examinateur"),
                    rs.getString("rapporteur_int"),
                    rs.getString("rapporteur_ext"),
                    rs.getDate("date_sout").toLocalDate()
                );
                
            }
            
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return sout;
    }
    
     //SELECT : afficher tous etudiant inscrit par niveau
    public List<Etudiant> EtudiantInscritParNiveau(String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.matricule,e.nom,e.prenom,e.parcours,e.niveau,e.adresse_email FROM "
                + "etudiant e JOIN soutenir s ON (e.matricule = s.matricule) WHERE e.niveau = ? ";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("parcours"),
                    rs.getString("niveau"),
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            
            return null;
        }
        return liste;
    }
  
    
     //SELECT : afficher effectif des etudiant inscrit par niveau
    public int NbrEtudiantInscritParNiveau(String niveau){
        int total = 0;
        String sql = "SELECT COUNT(*) As effectif FROM "
                + "etudiant e JOIN soutenir s ON "
                + "(e.matricule = s.matricule) WHERE e.niveau = ?";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) total = rs.getInt("effectif");
            
        }catch(SQLException ex){
            System.out.println("vide: "+ ex.getMessage());
            return total;
        }
        return total;
    }
    
     //SELECT : afficher tous etudiant inscrit par niveau non sotenus
    public List<Etudiant> EtudiantNonEffectuerSoutenance(String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NULL "
                + "AND date_sout >= CURRENT_DATE ORDER BY e.matricule";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("parcours"),
                    rs.getString("niveau"),
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
      
         //SELECT : afficher tous etudiant inscrit par niveau
    public int nbrEtudiantNonEffectueSoutenance(String niveau){
        int total = 0;
        String sql = "SELECT  COUNT(*) As effectif FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NULL "
                + "AND date_sout >= CURRENT_DATE ORDER BY e.matricule";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) total = rs.getInt("effectif"); 
            
        }catch(SQLException ex){
            
            return 0;
        }
        return total;
    }
     //SELECT : afficher note d'etudiant par niveau entre deux date
    public List<EtudiantNote> NoteEtudiant(String niveau,LocalDate datePrec,LocalDate dateSuiv ){
        List<EtudiantNote> liste = new ArrayList();
        String sql = "SELECT e.*,s.note  FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NOT NULL "
                + "AND date_sout >= ? AND date_sout <= ? ORDER BY e.matricule";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            Date suiv = Date.valueOf(dateSuiv);
            Date prec = Date.valueOf(datePrec);
            ps.setString(1, niveau);
            ps.setDate(2, suiv);
            ps.setDate(3, prec);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                EtudiantNote e = new EtudiantNote(
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("parcours"),
                    rs.getString("niveau"),
                    rs.getString("adresse_email"),
                    rs.getInt("note")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            System.out.println("Erreur: " + ex.getMessage());
            return null;
            
        }
        return liste;
    }
    
     public Integer NoteEtudiant(String matricule,String annee){
        String sql = "SELECT s.note  FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.matricule = ? AND s.annee_univ = ? ";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, matricule);
            ps.setString(2, annee);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()) {
                return rs.getInt("note");
            } 

        }catch(SQLException ex){
            System.err.println(" noty null");
        }
        return null;
        
    }
    
     //SELECT : afficher tous etudiant qui a terminé son soutenance
    public List<Etudiant> EtudiantEffectuerSoutenance(String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NOT NULL "
                + "AND date_sout <= CURRENT_DATE ORDER BY e.matricule";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("parcours"),
                    rs.getString("niveau"),
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    
      
         //SELECT : afficher tous etudiant inscrit par niveau
    public int nbrEtudiantEffectuerSoutenance(String niveau){
        int total = 0;
        String sql = "SELECT COUNT(*) As effectif FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NOT NULL "
                + "AND date_sout <= CURRENT_DATE ORDER BY e.matricule";
         try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) total = rs.getInt("effectif"); 
            
        }catch(SQLException ex){
            
            return 0;
        }
        return total;
    }
     //SELECT : afficher tous etudiant soutenus aujourd'hui par niveau
    public List<Etudiant> SoutenanceAjourdhui(String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NULL "
                + "AND date_sout = CURRENT_DATE ORDER BY e.matricule";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("parcours"),
                    rs.getString("niveau"),
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }

     public int nbrSoutenanceAjourdhui(String niveau){
        int total = 0;
        String sql = "SELECT COUNT(*) As effectif FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NULL "
                + "AND date_sout = CURRENT_DATE ORDER BY e.matricule";
         try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            if(rs.next()) total = rs.getInt("effectif"); 
            
        }catch(SQLException ex){
            
            return 0;
        }
        return total;
    }
     //SELECT : afficher tous etudiant par niveau avec un soutenance retard
    public List<Etudiant> SoutenanceRetard(String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE e.niveau = ? AND s.note IS NULL AND date_sout < CURRENT_DATE ORDER BY e.matricule";
        try(Connection conn = DBConnexion.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, niveau);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Etudiant e = new Etudiant(
                    rs.getString("matricule"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("parcours"),
                    rs.getString("niveau"),
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    
    //SELECT : affichage à partir recherche
    public List<Etudiant> rechercheTous(String motCle ,String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE (e.matricule LIKE ? OR e.nom LIKE ? OR e.prenom LIKE ?) AND e.niveau = ?";
        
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
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    
    public List<Etudiant> rechercheAujourdhui(String motCle ,String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE (e.matricule LIKE ? OR e.nom LIKE ? OR e.prenom LIKE ?) "
                + "AND e.niveau = ? AND s.note IS NULL "
                + "AND date_sout = CURRENT_DATE ORDER BY e.matricule";
        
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
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    public List<Etudiant> rechercheTermine(String motCle ,String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE (e.matricule LIKE ? OR e.nom LIKE ? OR e.prenom LIKE ?) "
                + "AND e.niveau = ? AND s.note IS NOT NULL "
                + "AND date_sout <= CURRENT_DATE ORDER BY e.matricule";
        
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
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
    public List<Etudiant> rechercheAttente(String motCle ,String niveau){
        List<Etudiant> liste = new ArrayList();
        String sql = "SELECT e.* FROM etudiant e JOIN soutenir s ON (e.matricule = s.matricule) "
                + "WHERE (e.matricule LIKE ? OR e.nom LIKE ? OR e.prenom LIKE ?) AND e.niveau = ?"
                + "AND s.note IS NULL AND date_sout >= CURRENT_DATE ORDER BY e.matricule";
        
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
                    rs.getString("adresse_email")
                );
                liste.add(e);
            }
            
        }catch(SQLException ex){
            return null;
        }
        return liste;
    }
}
