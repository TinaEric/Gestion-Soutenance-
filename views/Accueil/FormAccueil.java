
package views.Accueil;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import model.DB_CRUD.EtudiantDB;
import model.DB_CRUD.OrganismeDB;
import model.DB_CRUD.ProfesseurDB;
import model.DB_CRUD.SoutenirDB;
import raven.modal.ModalDialog;
import raven.modal.component.SimpleModalBorder;

public class FormAccueil extends javax.swing.JPanel {

    private final EtudiantDB etudiant = new EtudiantDB();
    private final OrganismeDB organisme = new OrganismeDB();
    private final ProfesseurDB professeur = new ProfesseurDB();
    private final SoutenirDB soute = new SoutenirDB();
    public FormAccueil() {
        initComponents();
        setOpaque(false);
        initialisation();
    }
    
   private void initialisation(){
       
      nbrEtu.setText(Integer.toString(etudiant.nbrEtudiant()));
      nbrOrg.setText(Integer.toString(organisme.effectif()));
      nbrProf.setText(Integer.toString(professeur.effectif()));
      
      String TextNow = ":  Aucune Soutenance à faire Aujourd'hui !";
      int totalnow = soute.nbrSoutenanceAjourdhui("L1") + soute.nbrSoutenanceAjourdhui("L2") + soute.nbrSoutenanceAjourdhui("L3")+soute.nbrSoutenanceAjourdhui("M1")+soute.nbrSoutenanceAjourdhui("M2");
      if (totalnow  > 0){
          TextNow = ": Il y a  " + totalnow + "  Soutenance Aujourd'hui";
      }
      aujourdhui.setText(TextNow);
      
      String TextEffectue = ":  Aucune Soutenance éffecuée pour le moment!";
      int totaleffectue = soute.nbrEtudiantEffectuerSoutenance("L1") + soute.nbrEtudiantEffectuerSoutenance("L2") + soute.nbrEtudiantEffectuerSoutenance("L3")+soute.nbrEtudiantEffectuerSoutenance("M1")+soute.nbrEtudiantEffectuerSoutenance("M2");
      if (totaleffectue  > 0){
          TextEffectue =":  " + totaleffectue + "  Soutenance éffectuée";
      }
      effectuer.setText(TextEffectue);
      
      String TextNonEffectue = ":  Aucune Soutenance prevus pour le moment";
      int totaleNoneffectue = soute.nbrEtudiantNonEffectueSoutenance("L1") + soute.nbrEtudiantNonEffectueSoutenance("L2") + soute.nbrEtudiantNonEffectueSoutenance("L3")+soute.nbrEtudiantNonEffectueSoutenance("M1")+soute.nbrEtudiantNonEffectueSoutenance("M2");
      if (totaleNoneffectue  > 0){
          TextNonEffectue =":  " + totaleNoneffectue + "  Soutenance non éffectuée";
      }
      encours.setText(TextNonEffectue);
      
      String TextNonInscrit = ":  Aucune Etudiant non inscrit pour la soutenance pour le moment !";
      int totaleNonInscrit = soute.nbrEtudiantNonInscrit("L1") + soute.nbrEtudiantNonInscrit("L2") + soute.nbrEtudiantNonInscrit("L3")+soute.nbrEtudiantNonInscrit("M1")+soute.nbrEtudiantNonInscrit("M2");
      if (totaleNonInscrit  > 0){
          TextNonInscrit =":  " + totaleNonInscrit + "  Etudiants n'ont pas encore inscrit dans la Soutenance";
      }
      noninscrit.setText(TextNonInscrit);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kGradientPanel5 = new com.k33ptoo.components.KGradientPanel();
        jLabel6 = new javax.swing.JLabel();
        nbrProf2 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        jLabel2 = new javax.swing.JLabel();
        nbrProf = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        btnFerme = new javax.swing.JButton();
        btnClose = new javax.swing.JButton();
        kGradientPanel4 = new com.k33ptoo.components.KGradientPanel();
        jLabel3 = new javax.swing.JLabel();
        nbrEtu = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        kGradientPanel6 = new com.k33ptoo.components.KGradientPanel();
        jLabel8 = new javax.swing.JLabel();
        nbrOrg = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        kGradientPanel2 = new com.k33ptoo.components.KGradientPanel();
        aujourdhui = new javax.swing.JLabel();
        effectuer = new javax.swing.JLabel();
        encours = new javax.swing.JLabel();
        noninscrit = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();

        kGradientPanel5.setkBorderRadius(40);
        kGradientPanel5.setkStartColor(new java.awt.Color(0, 122, 255));
        kGradientPanel5.setOpaque(false);

        jLabel6.setFont(new java.awt.Font("Century Gothic", 3, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Encadrement");

        nbrProf2.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        nbrProf2.setForeground(new java.awt.Color(255, 255, 255));
        nbrProf2.setText("150");

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/profy - Copie.png"))); // NOI18N

        javax.swing.GroupLayout kGradientPanel5Layout = new javax.swing.GroupLayout(kGradientPanel5);
        kGradientPanel5.setLayout(kGradientPanel5Layout);
        kGradientPanel5Layout.setHorizontalGroup(
            kGradientPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(kGradientPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(kGradientPanel5Layout.createSequentialGroup()
                        .addComponent(nbrProf2, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                        .addComponent(jLabel7)))
                .addGap(14, 14, 14))
        );
        kGradientPanel5Layout.setVerticalGroup(
            kGradientPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(kGradientPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nbrProf2, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );

        setPreferredSize(new java.awt.Dimension(851, 591));

        kGradientPanel1.setkBorderRadius(40);
        kGradientPanel1.setkFillBackground(false);
        kGradientPanel1.setkStartColor(new java.awt.Color(0, 122, 255));
        kGradientPanel1.setOpaque(false);

        jLabel2.setFont(new java.awt.Font("Century Gothic", 2, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Encadrement");

        nbrProf.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        nbrProf.setForeground(new java.awt.Color(255, 255, 255));
        nbrProf.setText("150");

        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/profy - Copie.png"))); // NOI18N

        javax.swing.GroupLayout kGradientPanel1Layout = new javax.swing.GroupLayout(kGradientPanel1);
        kGradientPanel1.setLayout(kGradientPanel1Layout);
        kGradientPanel1Layout.setHorizontalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(28, Short.MAX_VALUE))
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addComponent(nbrProf, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel4)
                        .addGap(15, 15, 15))))
        );
        kGradientPanel1Layout.setVerticalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nbrProf, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(12, 12, 12))
        );

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/bleu.png"))); // NOI18N

        btnFerme.setBackground(new java.awt.Color(42, 53, 63));
        btnFerme.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/moin.png"))); // NOI18N
        btnFerme.setBorderPainted(false);
        btnFerme.setFocusable(false);
        btnFerme.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFermeActionPerformed(evt);
            }
        });

        btnClose.setBackground(new java.awt.Color(42, 53, 63));
        btnClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/clos.png"))); // NOI18N
        btnClose.setBorderPainted(false);
        btnClose.setFocusable(false);
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });

        kGradientPanel4.setkBorderRadius(40);
        kGradientPanel4.setkFillBackground(false);
        kGradientPanel4.setkStartColor(new java.awt.Color(0, 122, 255));
        kGradientPanel4.setOpaque(false);

        jLabel3.setFont(new java.awt.Font("Century Gothic", 2, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Etudiants");

        nbrEtu.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        nbrEtu.setForeground(new java.awt.Color(255, 255, 255));
        nbrEtu.setText("150");

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/etud - Copie.png"))); // NOI18N

        javax.swing.GroupLayout kGradientPanel4Layout = new javax.swing.GroupLayout(kGradientPanel4);
        kGradientPanel4.setLayout(kGradientPanel4Layout);
        kGradientPanel4Layout.setHorizontalGroup(
            kGradientPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel4Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(nbrEtu, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(15, 15, 15))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, kGradientPanel4Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        kGradientPanel4Layout.setVerticalGroup(
            kGradientPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel4Layout.createSequentialGroup()
                .addGroup(kGradientPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kGradientPanel4Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabel5))
                    .addGroup(kGradientPanel4Layout.createSequentialGroup()
                        .addGap(5, 5, 5)
                        .addComponent(nbrEtu, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(2, 2, 2)
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        kGradientPanel6.setkBorderRadius(40);
        kGradientPanel6.setkFillBackground(false);
        kGradientPanel6.setkStartColor(new java.awt.Color(0, 122, 255));
        kGradientPanel6.setOpaque(false);

        jLabel8.setFont(new java.awt.Font("Century Gothic", 2, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Organisme");

        nbrOrg.setFont(new java.awt.Font("Century Gothic", 1, 36)); // NOI18N
        nbrOrg.setForeground(new java.awt.Color(255, 255, 255));
        nbrOrg.setText("150");

        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/orga - Copie.png"))); // NOI18N

        javax.swing.GroupLayout kGradientPanel6Layout = new javax.swing.GroupLayout(kGradientPanel6);
        kGradientPanel6.setLayout(kGradientPanel6Layout);
        kGradientPanel6Layout.setHorizontalGroup(
            kGradientPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel6Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(kGradientPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(kGradientPanel6Layout.createSequentialGroup()
                        .addComponent(nbrOrg, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9))
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        kGradientPanel6Layout.setVerticalGroup(
            kGradientPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel6Layout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(kGradientPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kGradientPanel6Layout.createSequentialGroup()
                        .addComponent(nbrOrg, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(kGradientPanel6Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jLabel8)
                .addGap(14, 14, 14))
        );

        jLabel10.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(154, 159, 165));
        jLabel10.setText("Annonces");

        kGradientPanel2.setkBorderRadius(40);
        kGradientPanel2.setkEndColor(new java.awt.Color(48, 60, 71));
        kGradientPanel2.setkStartColor(new java.awt.Color(48, 60, 71));
        kGradientPanel2.setOpaque(false);

        aujourdhui.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        aujourdhui.setForeground(new java.awt.Color(200, 200, 200));
        aujourdhui.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/barre-bleu.png"))); // NOI18N
        aujourdhui.setText(":  Aucun Soutenance d'Aujourd'hui.");

        effectuer.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        effectuer.setForeground(new java.awt.Color(200, 200, 200));
        effectuer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/barre-vert.png"))); // NOI18N
        effectuer.setText(":  23 Soutenance effectué.");

        encours.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        encours.setForeground(new java.awt.Color(200, 200, 200));
        encours.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/barre-jaune.png"))); // NOI18N
        encours.setText(":  42 Soutenances en cours.");

        noninscrit.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        noninscrit.setForeground(new java.awt.Color(200, 200, 200));
        noninscrit.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/barre-rouge.png"))); // NOI18N
        noninscrit.setText(":  150 Etudiants n'ont pas encore inscrit dans la soutenance.");

        javax.swing.GroupLayout kGradientPanel2Layout = new javax.swing.GroupLayout(kGradientPanel2);
        kGradientPanel2.setLayout(kGradientPanel2Layout);
        kGradientPanel2Layout.setHorizontalGroup(
            kGradientPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel2Layout.createSequentialGroup()
                .addGap(197, 197, 197)
                .addGroup(kGradientPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(aujourdhui, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(encours, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(effectuer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(noninscrit, javax.swing.GroupLayout.DEFAULT_SIZE, 437, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        kGradientPanel2Layout.setVerticalGroup(
            kGradientPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel2Layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(aujourdhui)
                .addGap(14, 14, 14)
                .addComponent(effectuer)
                .addGap(14, 14, 14)
                .addComponent(encours)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                .addComponent(noninscrit)
                .addGap(25, 25, 25))
        );

        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/logoENI.png"))); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnFerme, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(kGradientPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(kGradientPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(98, 98, 98)
                        .addComponent(kGradientPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(88, 88, 88)
                        .addComponent(kGradientPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(192, 192, 192)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 373, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel10)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 279, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(44, 44, 44)))))
                .addGap(80, 80, 80))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnFerme)
                    .addComponent(btnClose))
                .addGap(13, 13, 13)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel10)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(kGradientPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(kGradientPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(kGradientPanel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(35, 35, 35)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(kGradientPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(65, 65, 65))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnFermeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFermeActionPerformed
          java.awt.Window win = SwingUtilities.getWindowAncestor(this);
          if (win != null && win instanceof JFrame){
              JFrame fram = (JFrame) win;
              fram.setState(JFrame.ICONIFIED);
          }
    }//GEN-LAST:event_btnFermeActionPerformed

    private void btnCloseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCloseActionPerformed
        SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
            new SimpleModalBorder.Option("Non", SimpleModalBorder.CANCEL_OPTION),
            new SimpleModalBorder.Option("Oui", SimpleModalBorder.OK_OPTION)
        };
        JLabel label = new JLabel("Voulez vous vraiment quitter ?");
        label.setBorder(new EmptyBorder(5, 25, 5, 25));
        ModalDialog.showModal(this, new SimpleModalBorder(label, "Confirmation", options, (mc, i) -> {
            if (i == SimpleModalBorder.OK_OPTION) {
                System.exit(0);
            }
        }));
    }//GEN-LAST:event_btnCloseActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel aujourdhui;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnFerme;
    private javax.swing.JLabel effectuer;
    private javax.swing.JLabel encours;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private com.k33ptoo.components.KGradientPanel kGradientPanel1;
    private com.k33ptoo.components.KGradientPanel kGradientPanel2;
    private com.k33ptoo.components.KGradientPanel kGradientPanel4;
    private com.k33ptoo.components.KGradientPanel kGradientPanel5;
    private com.k33ptoo.components.KGradientPanel kGradientPanel6;
    private javax.swing.JLabel nbrEtu;
    private javax.swing.JLabel nbrOrg;
    private javax.swing.JLabel nbrProf;
    private javax.swing.JLabel nbrProf2;
    private javax.swing.JLabel noninscrit;
    // End of variables declaration//GEN-END:variables
}
