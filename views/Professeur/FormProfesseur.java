
package views.Professeur;

import AppMain.AppMain;
import Components.Notification;
import Controller.EtudiantController;
import Controller.ProfesseurController;
import com.formdev.flatlaf.FlatClientProperties;
import javax.swing.table.DefaultTableModel;
import views.Etudiant.CheckBoxTable;
import views.Etudiant.TableHeaderAlignment;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import model.DB_CRUD.DBConnexion;
import model.Etudiant;
import model.Professeur;
import raven.modal.ModalDialog;
import raven.modal.Toast;
//import raven.modal.Toast;
import raven.modal.component.SimpleModalBorder;
import raven.modal.option.BorderOption;

public class FormProfesseur extends javax.swing.JPanel {

    AppMain place = new AppMain();
    private ProfesseurController Control = new ProfesseurController();
    public FormProfesseur() {
        initComponents();
        setOpaque(false);
        init();
        
    }
    
    private void init() {
        // GlassPanePopup.install(this);
        //Notifications.getInstance().setJFrame(this);

        table.getTableHeader().putClientProperty(FlatClientProperties.STYLE, ""
                + "height:30;"
                + "hoverBackground:null;"
                + "pressedBackground:null;"
                + "separatorColor:#2A353F;"
                + "font:bold;"
                + "background:#2A353F;");

        table.putClientProperty(FlatClientProperties.STYLE, ""
                + "rowHeight:40;"
                + "showHorizontalLines:true;"
                + "intercellSpacing:0,1;"
                + "cellFocusColor:#303C47;"
                + "selectionBackground:#303C47;"
                + "selectionForeground:$Table.foreground;");

        scroll.getVerticalScrollBar().putClientProperty(FlatClientProperties.STYLE, ""
                + "trackArc:999;"
                + "trackInsets:3,3,3,3;"
                + "thumbInsets:3,3,3,3;"
                + "background:$Table.background;");
        
        table.getColumnModel().getColumn(0).setHeaderRenderer(new CheckBoxTable(table, 0));
        table.getTableHeader().setDefaultRenderer(new TableHeaderAlignment(table));
            // init default modal
        ModalDialog.getDefaultOption()
                .setOpacity(0.3f)
                .getLayoutOption().setAnimateScale(0.1f);
        ModalDialog.getDefaultOption()
                .getBorderOption()
                .setShadow(BorderOption.Shadow.MEDIUM);

        try {
           if(!DBConnexion.testConnection()){
               Toast.show(place, Toast.Type.WARNING, "Verifier la connexion à la base de données!");
           }
            loadData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    
    private  void loadData(){
        try {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            if (table.isEditing()) {
                table.getCellEditor().stopCellEditing();
            }
            model.setRowCount(0);
            
            List<Professeur> lista = Control.afficherTousProfesseur();
            effectif.setText(Integer.toString(Control.effectifProfesseur()));
            result.setText("Effectif Total:");
            if (lista != null){
                for (Professeur d : lista) {
                    model.addRow(d.toTableRow());
                }
            }
            if (model.getRowCount() == 0){
                plaquette.setText("Aucun Professeur trouvé pour le moment!");
            }else{
                plaquette.setText("");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    private void searchData(String search) {
        try {
            DefaultTableModel model = (DefaultTableModel) table.getModel();
            if (table.isEditing()) {
                table.getCellEditor().stopCellEditing();
            }
            model.setRowCount(0);
            List<Professeur> lista = Control.rechercheProfsseur(search);
            if (lista != null){
                for (Professeur d : lista) {
                    model.addRow(d.toTableRow());
                }
            }
            if (model.getRowCount() == 0){
                plaquette.setText("Aucun resultat trouvé pour ' " + search + " '");
            }else{
                plaquette.setText("");
            } 
            effectif.setText(Integer.toString(model.getRowCount()));
            result.setText("Resultat :");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnClose1 = new javax.swing.JButton();
        btnFerme1 = new javax.swing.JButton();
        panel = new com.k33ptoo.components.KGradientPanel();
        scroll = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        panel1 = new com.k33ptoo.components.KGradientPanel();
        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        txtSearch = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnSuppimer = new javax.swing.JButton();
        btnAjouter = new javax.swing.JButton();
        btnModifier = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        btnClose = new javax.swing.JButton();
        btnFerme = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        plaquette = new javax.swing.JLabel();
        effectif = new javax.swing.JLabel();
        result = new javax.swing.JLabel();

        btnClose1.setBackground(new java.awt.Color(42, 53, 63));
        btnClose1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/clos.png"))); // NOI18N
        btnClose1.setBorderPainted(false);
        btnClose1.setFocusable(false);
        btnClose1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnClose1ActionPerformed(evt);
            }
        });

        btnFerme1.setBackground(new java.awt.Color(42, 53, 63));
        btnFerme1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/moin.png"))); // NOI18N
        btnFerme1.setBorderPainted(false);
        btnFerme1.setFocusable(false);
        btnFerme1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFerme1ActionPerformed(evt);
            }
        });

        panel.setkBorderRadius(40);
        panel.setkEndColor(new java.awt.Color(59, 72, 84));
        panel.setkStartColor(new java.awt.Color(59, 72, 84));
        panel.setOpaque(false);

        scroll.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));

        table.setBackground(new java.awt.Color(59, 72, 84));
        table.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "SELECT", "ID PROF", "NOM ", "PRENOM", "CIVILITE", "GRADE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table.setShowHorizontalLines(true);
        table.getTableHeader().setReorderingAllowed(false);
        scroll.setViewportView(table);
        if (table.getColumnModel().getColumnCount() > 0) {
            table.getColumnModel().getColumn(0).setMinWidth(55);
            table.getColumnModel().getColumn(0).setPreferredWidth(55);
            table.getColumnModel().getColumn(0).setMaxWidth(55);
            table.getColumnModel().getColumn(1).setMinWidth(90);
            table.getColumnModel().getColumn(1).setPreferredWidth(100);
            table.getColumnModel().getColumn(1).setMaxWidth(100);
            table.getColumnModel().getColumn(4).setMinWidth(50);
            table.getColumnModel().getColumn(4).setPreferredWidth(90);
            table.getColumnModel().getColumn(4).setMaxWidth(90);
            table.getColumnModel().getColumn(5).setMinWidth(200);
            table.getColumnModel().getColumn(5).setPreferredWidth(250);
        }

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 823, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 395, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57))
        );

        panel1.setkBorderRadius(35);
        panel1.setkEndColor(new java.awt.Color(59, 72, 84));
        panel1.setkStartColor(new java.awt.Color(59, 72, 84));
        panel1.setOpaque(false);

        kGradientPanel1.setBackground(new java.awt.Color(59, 72, 84));
        kGradientPanel1.setkBorderRadius(40);
        kGradientPanel1.setkEndColor(new java.awt.Color(0, 122, 255));
        kGradientPanel1.setkFillBackground(false);
        kGradientPanel1.setkStartColor(new java.awt.Color(0, 122, 255));

        txtSearch.setBackground(new java.awt.Color(59, 72, 84));
        txtSearch.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtSearch.setForeground(new java.awt.Color(200, 200, 200));
        txtSearch.setText("Recherche...");
        txtSearch.setBorder(null);
        txtSearch.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtSearchFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtSearchFocusLost(evt);
            }
        });
        txtSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSearchKeyReleased(evt);
            }
        });

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/search.png"))); // NOI18N

        javax.swing.GroupLayout kGradientPanel1Layout = new javax.swing.GroupLayout(kGradientPanel1);
        kGradientPanel1.setLayout(kGradientPanel1Layout);
        kGradientPanel1Layout.setHorizontalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        kGradientPanel1Layout.setVerticalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(txtSearch))
                .addContainerGap())
        );

        btnSuppimer.setBackground(new java.awt.Color(42, 53, 63));
        btnSuppimer.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnSuppimer.setForeground(new java.awt.Color(200, 200, 200));
        btnSuppimer.setText("Supprimer");
        btnSuppimer.setFocusable(false);
        btnSuppimer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuppimerActionPerformed(evt);
            }
        });

        btnAjouter.setBackground(new java.awt.Color(42, 53, 63));
        btnAjouter.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnAjouter.setForeground(new java.awt.Color(200, 200, 200));
        btnAjouter.setText("Nouveau");
        btnAjouter.setFocusable(false);
        btnAjouter.setMaximumSize(new java.awt.Dimension(89, 36));
        btnAjouter.setMinimumSize(new java.awt.Dimension(89, 36));
        btnAjouter.setPreferredSize(new java.awt.Dimension(89, 36));
        btnAjouter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAjouterActionPerformed(evt);
            }
        });

        btnModifier.setBackground(new java.awt.Color(42, 53, 63));
        btnModifier.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnModifier.setForeground(new java.awt.Color(200, 200, 200));
        btnModifier.setText("Modifier");
        btnModifier.setFocusable(false);
        btnModifier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModifierActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(kGradientPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnAjouter, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnModifier, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSuppimer, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAjouter, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSuppimer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(kGradientPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnModifier, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
        );

        jLabel3.setFont(new java.awt.Font("Franklin Gothic Book", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Encadrement");

        jSeparator1.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));

        jSeparator2.setBackground(new java.awt.Color(42, 53, 63));
        jSeparator2.setForeground(new java.awt.Color(42, 53, 63));
        jSeparator2.setOpaque(true);

        btnClose.setBackground(new java.awt.Color(42, 53, 63));
        btnClose.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/clos.png"))); // NOI18N
        btnClose.setBorderPainted(false);
        btnClose.setFocusable(false);
        btnClose.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCloseActionPerformed(evt);
            }
        });

        btnFerme.setBackground(new java.awt.Color(42, 53, 63));
        btnFerme.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/moin.png"))); // NOI18N
        btnFerme.setBorderPainted(false);
        btnFerme.setFocusable(false);
        btnFerme.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFermeActionPerformed(evt);
            }
        });

        jSeparator3.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));

        plaquette.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        plaquette.setForeground(new java.awt.Color(204, 204, 204));

        effectif.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        effectif.setForeground(new java.awt.Color(0, 122, 255));
        effectif.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        effectif.setText("45");

        result.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        result.setForeground(new java.awt.Color(255, 255, 255));
        result.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        result.setText("Effecif Total : ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(339, 339, 339)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, 118, Short.MAX_VALUE)
                            .addComponent(jSeparator1)
                            .addComponent(jSeparator2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFerme, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(effectif, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSeparator3))
                .addGap(40, 40, 40))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnFerme)
                            .addComponent(btnClose))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, 414, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(33, 33, 33))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(effectif, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, 0)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSearchFocusGained

        txtSearch.setCaretColor(new Color(200,200,200));
        if(!txtSearch.getText().equals("Recherche...")){
            String val = txtSearch.getText();
            txtSearch.setText(val);
            txtSearch.setForeground(new Color(255,255,255));
        }else{
            txtSearch.setForeground(new Color(255,255,255));
            txtSearch.setText("");
        }
    }//GEN-LAST:event_txtSearchFocusGained

    private void txtSearchFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSearchFocusLost

        if (String.valueOf(txtSearch.getText()).isEmpty()){
            txtSearch.setForeground(new Color(154, 159, 165));
            txtSearch.setText("Recherche...");
            loadData();
        }
    }//GEN-LAST:event_txtSearchFocusLost

    private void btnSuppimerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuppimerActionPerformed
        List<Professeur> list = getSelectedData();
        if (!list.isEmpty()) {
            SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                        new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
                        new SimpleModalBorder.Option("Supprimer", SimpleModalBorder.OK_OPTION)
            };
            String val = (list.size() > 1)? " ces " +list.size()+" Professeurs ? " : "cet Professeur ?";
            String val2 = (list.size() > 1)?  +list.size()+ " Professeurs sont supprimés avec succées" : "Un Professeur est supprimé avec succés";
             JLabel label = new JLabel("Voulez vous vraiment Supprimer " + val);
                label.setBorder(new EmptyBorder(5, 25, 5, 25));
                ModalDialog.showModal(this, new SimpleModalBorder(label, "Suppression du Professeur", options, (mc, i) -> {
                    if (i == SimpleModalBorder.OK_OPTION) {
                        try {
                            for (Professeur d : list) {
                                Control.supprimerProfesseur(d);  
                            }
                            Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, val2);
                            notifie.showNotification();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        loadData();
                        }
                }));
        }else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner quelque Professeur à supprimer!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_btnSuppimerActionPerformed

    private void btnAjouterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAjouterActionPerformed
         FormulaireProf form = new FormulaireProf();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
            new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
            new SimpleModalBorder.Option("Ajouter", SimpleModalBorder.OK_OPTION)
        };
        SimpleModalBorder modal = new SimpleModalBorder(form,"Nouveau Professeur",options,((mc, i) -> {
            if (i == SimpleModalBorder.OK_OPTION) {
                    if(!form.verifier()){
                        Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Impossible d'ajouter avec ces informations invalide");
                        notifie.showNotification();
                        loadData();
                        return ;
                    }
                    try {
                        Control.ajouterProfesseur(form.getDonnee()); // ajouter dans BD
                    
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    loadData();
                } else if (i == SimpleModalBorder.OPENED) {
                    form.init();
            }
        }));
        
        ModalDialog.showModal(this,modal);                                     
    }//GEN-LAST:event_btnAjouterActionPerformed

    private void btnModifierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModifierActionPerformed
          FormulaireProf form = new FormulaireProf();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        List<Professeur> list = getSelectedData(); //alaina le data lay selectionena de stockena liste iazy manana model ModelEmployee
        if (!list.isEmpty()) { // rehefa tsy vide 
            if (list.size() == 1) { //  raha oatra element ray ihn le oselecitonena
                // size() : mi compter ny element anaty liste
                Professeur data = list.get(0); // alaina le liste vo selectioné izay tsy maints ray ihny  =>  get(0) "commence par 0)
                String id = data.getIdProf();
                form.loadDonnee(data); // (ModelDB, model)
                SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                    new SimpleModalBorder.Option("Cancel", SimpleModalBorder.CANCEL_OPTION),
                    new SimpleModalBorder.Option("Update", SimpleModalBorder.OK_OPTION)
                };
                ModalDialog.showModal(this, new SimpleModalBorder(form, "Modification du Professeur", options, (mc, i) -> {
                        if (i == SimpleModalBorder.OK_OPTION) {
                            if(!form.verifier()){
                                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Impossible d'ajouter avec ces informations invalide");
                                notifie.showNotification();
                                loadData();
                                return ;
                            }
                            try {
                                Professeur dataEdit = form.getDonnee(); //recuperation des données du formulaire
                                dataEdit.setIdProf(id);
                                Control.modifierProfesseur(dataEdit);
                                loadData();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            loadData();
                        } else if (i == SimpleModalBorder.OPENED) {
                            form.init();
                        }
                }));
            } else {
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Veuillez un seul Professeur à modifier");
                notifie.showNotification();
            }
        } else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner un Professeur pour modifier!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_btnModifierActionPerformed
    
     
    private List<Professeur> getSelectedData() {
        List<Professeur> list = new ArrayList<>();
        for (int i = 0; i < table.getRowCount(); i++) {
            if ((boolean) table.getValueAt(i, 0)) {   
                Professeur data = new Professeur(table.getValueAt(i, 1).toString(),table.getValueAt(i, 2).toString(), table.getValueAt(i, 3).toString(), table.getValueAt(i, 4).toString(), table.getValueAt(i, 5).toString());
                list.add(data);
            }
        }
        return list;
    }
    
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

    private void btnFermeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFermeActionPerformed
         java.awt.Window win = SwingUtilities.getWindowAncestor(this);
          if (win != null && win instanceof JFrame){
              JFrame fram = (JFrame) win;
              fram.setState(JFrame.ICONIFIED);
          }
    }//GEN-LAST:event_btnFermeActionPerformed

    private void btnClose1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClose1ActionPerformed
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
    }//GEN-LAST:event_btnClose1ActionPerformed

    private void btnFerme1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFerme1ActionPerformed
        java.awt.Window win = SwingUtilities.getWindowAncestor(this);
        if (win != null && win instanceof JFrame){
            JFrame fram = (JFrame) win;
            fram.setState(JFrame.ICONIFIED);
        }
    }//GEN-LAST:event_btnFerme1ActionPerformed

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        searchData(txtSearch.getText().trim());
    }//GEN-LAST:event_txtSearchKeyReleased


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAjouter;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnClose1;
    private javax.swing.JButton btnFerme;
    private javax.swing.JButton btnFerme1;
    private javax.swing.JButton btnModifier;
    private javax.swing.JButton btnSuppimer;
    private javax.swing.JLabel effectif;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private com.k33ptoo.components.KGradientPanel kGradientPanel1;
    private com.k33ptoo.components.KGradientPanel panel;
    private com.k33ptoo.components.KGradientPanel panel1;
    private javax.swing.JLabel plaquette;
    private javax.swing.JLabel result;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables
}
