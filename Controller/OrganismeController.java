
package Controller;

import AppMain.AppMain;
import Components.Notification;
import java.util.List;
import model.Organisme;
import model.DB_CRUD.OrganismeDB;

public class OrganismeController {

    OrganismeDB org = new OrganismeDB();
    AppMain place = new AppMain();
    
     public int effectifOrganisme(){
        return org.effectif();
    }
    
     //ajoute
    public  void ajouterOrganisme(Organisme e){
        if(org.estConnecter()){
            if(org.siOrganismeExiste(e.getDesign())){
                     //notification déjà existe
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet Organisme existe déjà dans l'enregistrement");
                notifie.showNotification();
            }else{
                if(org.ajouterOrganisme(e)){
                    //notification succes
                    Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un Organisme est ajouté avec succés");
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
    public void modifierOrganisme(Organisme e){
        if(org.estConnecter()){
            if(org.modifierOrganisme(e)){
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
    public void supprimerOrganisme(Organisme e){
        if(org.estConnecter()){
            if(!org.siOrganismeExiste(e.getDesign())){
                //notification: n'existe pas
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet Organisme est déjà supprimé dans l'enregistrement");
                notifie.showNotification();
            }else{
                if(org.supprimerOrganisme(e.getIdOrg())){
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
    public void supprimerTousOrganisme(){
        if(org.estConnecter()){
            if(org.supprimerTousOrganisme()){
                    //notification suppression succes
                Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "La suppression des Organismes est terminée avec succés");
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
    
    //?????comment la recuperer ?  Mbola mila table affichena anzy
    public List<Organisme> afficherTousOrganisme(){
        return org.afficherOrganisme();
        //verifier ny am views oe rah null de aucun resultats
    }
    
    public List<Organisme> rechercheOrganisme(String motCle){
        return org.rechercheOrganisme(motCle);
        //verifier ny am views oe rah null de aucun resultats
    }
}
