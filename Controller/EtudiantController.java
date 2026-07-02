
package Controller;

import java.util.List;
import model.Etudiant;
import model.DB_CRUD.EtudiantDB;
import Components.Notification;
import AppMain.AppMain;
//import java.util.List;

public class EtudiantController {

    EtudiantDB etud = new EtudiantDB();
    AppMain place = new AppMain();
    
    
    
    //ajoute
    public  void ajouterEtudiant(Etudiant e){
        if(etud.estConnecter()){
            if(etud.SiEtudiantExiste(e.getMatricule())){
                //notification déjà existe
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet Etudiant existe déjà dans l'enregistrement");
                notifie.showNotification();
            }else{
                if(etud.ajouterEtudiant(e)){
                    //notification succes
                    Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un Etudiant est ajouté avec succés");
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
    public void modifierEtudiant(Etudiant e){
        if(etud.estConnecter()){
            if(etud.SiEtudiantExiste(e.getMatricule())){
                //notification déjà existe
               Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Matricule existe déjà dans l'enregistrement!!");
                notifie.showNotification();
           }else{
                if(etud.modifierEtudiant(e)){
                    //notification succes
                    Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Modification d'un étudiant est terminé avec succé");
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
    public void modifierEtudiantSansMatricule(Etudiant e){
        if(etud.estConnecter()){
                if(etud.modifierEtudiant(e)){
                    //notification succes
                    Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Modification d'un étudiant est terminé avec succé");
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
    public void supprimerEtudiant(String matricule){
        if(etud.estConnecter()){
            if(!etud.SiEtudiantExiste(matricule)){
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet Etudiant est déjà supprimé dans l'enregistrement");
                notifie.showNotification();
            
            }else{
                if(etud.supprimerEtudiant(matricule)){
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
    public void supprimerTousEtudiant(){
        if(etud.estConnecter()){
            if(etud.supprimerTousEtudiant()){
                //notification suppression succes
                Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "La suppression des étudiants est terminées avec succés");
                notifie.showNotification();
            }else{
                //notification erreur teknique
                Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Il n'y a aucun Etudiant à supprimer dans l'enregistrement");
                notifie.showNotification();
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
    
    //mbola miampy an views
    public List<Etudiant> afficherTousEtudiant(String niv){
        if(etud.estConnecter()){
            if (etud.afficherTousEtudiant(niv) != null){
                return etud.afficherTousEtudiant(niv);
            } else {
                 Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Données vide!!");
                notifie.showNotification();
                return null;
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
            return null;
        }
    }
    
    public List<Etudiant> rechercheEtudiant(String motCle,String niv){
        if(etud.estConnecter()){
            if (etud.rechercheEtudiant(motCle,niv) != null){
            return etud.rechercheEtudiant(motCle,niv);
        } else {
             Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Données vide!!");
            notifie.showNotification();
            return null;
        }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
            return null;
        }
    }
    public int effectifEtudiant(String niv){
        return etud.effectif(niv);
    }
    public int nbrEtudiant(){
        return etud.nbrEtudiant();
    }
}
