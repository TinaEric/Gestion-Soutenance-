
package Controller;

import AppMain.AppMain;
import Components.Notification;
import java.awt.Desktop;
import java.io.File;
import java.util.List;
import model.Soutenir;
import model.DB_CRUD.SoutenirDB;
import java.time.LocalDate;
import model.DB_CRUD.ProcesVerbal;

public class SoutenirController {
    
    private final LocalDate today = LocalDate.now();
    SoutenirDB sout = new SoutenirDB();
    AppMain place = new AppMain();
    
    private void genererPV(String matr){
        String matricule = matr;
        String nomFic = "PV_du_" + matricule+".pdf";
        
        File dossierPv = new File("D:\\DossierPV");
        if (!dossierPv.exists()){
            dossierPv.mkdirs();
        }
        String Path = "D:\\DossierPV\\"+ nomFic;
        try{
            ProcesVerbal.genererPV(matricule, Path);
            if (Desktop.isDesktopSupported()){
                Desktop.getDesktop().open(new File(Path));
            }
            System.out.println("succéés ");
        }catch(Exception e){
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Une erreur de chargement du Procès Verbal ");
                notifie.showNotification();
                System.out.println("Cv: "  + e);
        }
    }
    
     //ajoute
    public  void ajouterEtudiantSoutenir(Soutenir e){
        if(sout.estConnecter()){
            if (e.getDateSout().isBefore(today)){
                 //notification date retard
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "La date choisi est déjà écoulée ");
                notifie.showNotification();
            }else{
                if(sout.SiEtudianDanstListe(e)){
                    //notification déjà existe
                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Déjà inscrit dans l'enregistrement de Soutenance");
                    notifie.showNotification();
                }else{
                    if(sout.ajouterEtudiantSoutenir(e)){
                        //notification succes
                        Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "L'inscription d'un Etudiant est terminée avec succés");
                        notifie.showNotification();
                    }else{
                        //notification erreur teknique
                        Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Une Erreur technique s'est produit! Veuillez Attendre quelque instant");
                        notifie.showNotification();
                    }
                }
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
     
    //Modification avant soutenance ===== EtudiantNonEffectuerSoutenance
    public void modifierAvantSoutenance(Soutenir e){
        if(sout.estConnecter()){
            if(!sout.SiEtudianDanstListe(e)){
                    //notification déjà existe
                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Etudiant non trouvé dans l'enregistrement");
                    notifie.showNotification();
            }else{
                 if(e.getDateSout().isBefore(today)){
                    //notification : C'est impossible ,soutenance considerer comme retard
                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Date invalide comme Soutenance en tard");
                    notifie.showNotification();
                }else{
                    if(sout.modifierInfosNonSoutenus(e)){
                        //notification succes
                        Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un modification est terminé avec succés");
                        notifie.showNotification();

                    }else{
                        //notification erreur teknique
                        Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Une Erreur technique s'est produit! Veuillez Attendre quelque instant");
                        notifie.showNotification();
                    } 
                 }
            } 
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
     
    //Modification apres soutenance ===== EtudiantEffectuerSoutenance
    public void modifierApresSoutenance(Soutenir e){
        if(sout.estConnecter()){
             if(!sout.SiEtudianDanstListe(e)){
                    //notification déjà existe
                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Etudiant non trouvé dans l'enregistrement");
                    notifie.showNotification();
            }else{
                if(e.getDateSout().isAfter(today)){
                    //notification : C'est impossible ,soutenance considerer comme non setenus mais deja un note
                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Date du soutenance invalide, cet étudiant est déjà soutenus");
                    notifie.showNotification();
                }else{
                    if(sout.modifierInfosSoutenus(e)){
                        //notification succes
                        Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un modification est terminé avec succés");
                        notifie.showNotification();
                        genererPV(e.getMatricule());
                    }else{
                        //notification erreur teknique
                        Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Une Erreur technique s'est produit! Veuillez Attendre quelque instant");
                        notifie.showNotification();
                    } 
                } 
             }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
    
    //Deliberation  ===== soutenanceAujourdhui
    public void Deliberation(Soutenir e){
        if(sout.estConnecter()){
            if(e.getDateSout().equals(today)){
                if(sout.Deliberation(e)){
                    //notification succes
                    Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, "Un etudiant est soutenu avec succés");
                    notifie.showNotification();
                    genererPV(e.getMatricule());
                }else{
                    //notification erreur teknique
                    Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "cet etudint est déjà soutenus!");
                    notifie.showNotification();
                } 
            }else if(e.getDateSout().isAfter(today)){
                //Notification : Attendez le tour
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Soutenance inaccèssible en dehors de date donné!");
                notifie.showNotification();
            }else{
                //Notification: en retard disqualifie
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Soutenance Disqualifié!,Déjà trop tard");
                notifie.showNotification();
            }
        }else{
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Connexion a echoué!!");
            notifie.showNotification();
        }
        
    }
    
    public void supprimerEtudiantSoutenance(Soutenir s){
        if(sout.estConnecter()){
             if(!sout.SiEtudianDanstListe(s)){
                    //notification etudiant non trouvé
                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Cet Etudiant est déjà supprimé dans l'enregistrement!");
                    notifie.showNotification();
            }else{
                if(sout.supprimerEtudiantSoutenance(s.getMatricule(), s.getAnneeUniv())){
                    //notification succes
                    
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
}
