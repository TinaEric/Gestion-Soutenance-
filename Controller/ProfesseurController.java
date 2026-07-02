
package Controller;

import AppMain.AppMain;
import Components.Notification;
import java.util.List;
import model.Professeur;
import model.DB_CRUD.ProfesseurDB;

public class ProfesseurController {

    ProfesseurDB prof = new ProfesseurDB();
    AppMain place = new AppMain();
    
    public int effectifProfesseur(){
        return prof.effectif();
    }
     
     //ajoute
    public  void ajouterProfesseur(Professeur e){
        if(prof.estConnecter()){
            if(prof.siProfExiste(e.getNom(), e.getPrenom())){
                //notification déjà existe
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet professeur existe déjà dans l'enregistrement");
                notifie.showNotification();
            }else{
                if(prof.ajouterProfesseur(e)){
                    //notification ajout succes
                    Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un professeur est ajouté avec succés");
                    notifie.showNotification();
                }else{
                    //notification erreur teknique
                    Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Une Erreur technique s'est produit! Veuillez Attendre quelque instant");
                    notifie.showNotification();
                }
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
     
    //Modifier 
    public void modifierProfesseur(Professeur e){
        if(prof.estConnecter()){
            if(prof.modifierProfesseur(e)){
                //notification modification succes
                Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un modification est terminé avec succés");
                notifie.showNotification();
            }else{
                //notification erreur teknique
                Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Une Erreur technique s'est produit! Veuillez Attendre quelque instant");
                notifie.showNotification();
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
    
     //supprimer
    public void supprimerProfesseur(Professeur p){
        if(prof.estConnecter()){
            if(!prof.siProfExiste(p.getNom(),p.getPrenom())){
                //notification: n'existe pas
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet professeur est déjà supprimé dans l'enregistrement");
                notifie.showNotification();
            }else{
                if(prof.supprimerProfesseur(p.getIdProf())){
                    //notification suppression succes
                }else{
                    //notification erreur teknique
                    Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Une Erreur technique s'est produit! Veuillez Attendre quelque instant");
                    notifie.showNotification();
                }
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    } 
    
    //supprimer tous
    public void supprimerTousProfesseur(){
        if(prof.estConnecter()){
            if(prof.supprimerTousProfesseur()){
                //notification suppression succes
                Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "La suppression des professeur dans l'enregistrement est terminé avec succés");
                notifie.showNotification();
            }else{
                //notification erreur teknique
                Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Il n'y a aucun Professeur à supprimer dans l'enregistrement");
                notifie.showNotification();
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
    //Mbola hiampy an views
    public List<Professeur> afficherTousProfesseur(){
        return prof.afficherProfesseur();
        //verifier ny am views oe rah null de aucun resultats
    }
    
    public List<Professeur> rechercheProfsseur(String motCle){
        return prof.rechercheProfesseur(motCle);
        //verifier ny am views oe rah null de aucun resultats
    }
}
