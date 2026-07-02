
package views.Soutenance;

import AppMain.AppMain;
import Components.Notification;
import Controller.EtudiantController;
import Controller.SoutenirController;
import com.formdev.flatlaf.FlatClientProperties;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTabbedPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.DB_CRUD.DBConnexion;
import model.DB_CRUD.EtudiantDB;
import model.DB_CRUD.SoutenirDB;
import model.Etudiant;
import model.Soutenir;
import raven.modal.ModalDialog;
import raven.modal.Toast;
import raven.modal.component.SimpleModalBorder;
import raven.modal.option.BorderOption;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import views.Etudiant.CheckBoxTable;
import views.Etudiant.TableHeaderAlignment;
import views.Soutenance.AfficheNote;

public class FormSoutenance extends javax.swing.JPanel {

     AppMain place = new AppMain();
     private SoutenirController Control = new SoutenirController();
     private SoutenirDB affiche = new SoutenirDB();
     
    public FormSoutenance() {
        initComponents();
        setOpaque(false);
        init();
       
    }
    
    private void init() {
         GlassPanePopup.install(place);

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
            /* 
                Tous les étudiants inscrits
                Soutenance en attente
                Soutenance Auourd'hui
                Soutenance validée
            */
            String niveauFiltre = NiveauListe.getSelectedItem().toString();
            String genreFiltre = genre.getSelectedItem().toString();
            switch (genreFiltre) {
                case "Tous les étudiants inscrits":
                    {
                        List<Etudiant> lista = affiche.EtudiantInscritParNiveau(niveauFiltre);
                        effectif.setText(Integer.toString(affiche.NbrEtudiantInscritParNiveau(niveauFiltre)));
                        result.setText("Effectif :");
                        if (lista != null){
                            for (Etudiant d : lista) {
                                model.addRow(d.toTableRowSout());
                            }
                        }       if (model.getRowCount() == 0){
                            plaquette.setText("Aucun Etudiant trouvé pour le moment!");
                        }else{
                            plaquette.setText("");
                        }   
                        break;
                    }
                case "Soutenance en attente":
                    {
                        List<Etudiant> lista = affiche.EtudiantNonEffectuerSoutenance(niveauFiltre);
                        effectif.setText(Integer.toString(affiche.nbrEtudiantNonEffectueSoutenance(niveauFiltre)));
                        result.setText("Effectif :");
                        if (lista != null){
                            for (Etudiant d : lista) {
                                model.addRow(d.toTableRow());
                            }
                        }       if (model.getRowCount() == 0){
                            plaquette.setText("Aucun Etudiant trouvé pour le moment!");
                        }else{
                            plaquette.setText("");
                        }       
                        break;
                    }
                case "Soutenance Auourd'hui":
                    {
                        List<Etudiant> lista = affiche.SoutenanceAjourdhui(niveauFiltre);
                        effectif.setText(Integer.toString(affiche.nbrSoutenanceAjourdhui(niveauFiltre)));
                        result.setText("Effectif :");
                        if (lista != null){
                            for (Etudiant d : lista) {
                                model.addRow(d.toTableRow());
                            }
                        }       if (model.getRowCount() == 0){
                            plaquette.setText("Aucun Etudiant trouvé pour le moment!");
                        }else{
                            plaquette.setText("");
                        }       
                        break;
                    }
                case "Soutenance validée":
                    {
                        List<Etudiant> lista = affiche.EtudiantEffectuerSoutenance(niveauFiltre);
                        effectif.setText(Integer.toString(affiche.nbrEtudiantEffectuerSoutenance(niveauFiltre)));
                        result.setText("Effectif :");
                        if (lista != null){
                            for (Etudiant d : lista) {
                                model.addRow(d.toTableRowSout());
                            }
                        }       
                        if (model.getRowCount() == 0){
                            plaquette.setText("Aucun Etudiant trouvé pour le moment!");
                        }else{
                            plaquette.setText("");
                        }       break;
                    }
                default:
                    break;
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
            String genreFiltre = genre.getSelectedItem().toString();
            String niveauFiltre = NiveauListe.getSelectedItem().toString();
            switch (genreFiltre) {
                case "Tous les étudiants inscrits":
                    {
                        List<Etudiant> lista = affiche.rechercheTous(search,niveauFiltre);
                        if (lista != null){
                            for (Etudiant d : lista) {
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
                        break;
                    }
                    case "Soutenance en attente":
                    {
                        List<Etudiant> lista = affiche.rechercheAttente(search,niveauFiltre);
                        if (lista != null){
                            for (Etudiant d : lista) {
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
                        break;
                    }
                    case "Soutenance Auourd'hui":
                    {
                        List<Etudiant> lista = affiche.rechercheAujourdhui(search,niveauFiltre);
                        if (lista != null){
                            for (Etudiant d : lista) {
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
                        break;
                    }
                    case "Soutenance validée":
                    {
                        List<Etudiant> lista = affiche.rechercheTermine(search,niveauFiltre);
                        if (lista != null){
                            for (Etudiant d : lista) {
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
                        break;
                    }
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
       
    
    private List<Soutenir> getSelectedData() {
        List<Soutenir> list = new ArrayList<>();
        for (int i = 0; i < table.getRowCount(); i++) {
           if ((boolean) table.getValueAt(i, 0)) {   
                Object obj = table.getValueAt(i, 1);
                String matricule = obj.toString();
                Soutenir data = affiche.ParMatricule(matricule);
               // Etudiant data = new Etudiant(Integer.parseInt(obj.toString()),table.getValueAt(i, 1).toString(), table.getValueAt(i, 2).toString(), table.getValueAt(i, 3).toString(), table.getValueAt(i, 4).toString(), table.getValueAt(i, 5).toString(), table.getValueAt(i, 6).toString());
               list.add(data);
            }
     }
        return list;
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jInternalFrame1 = new javax.swing.JInternalFrame();
        datePicker = new raven.datetime.component.date.DatePicker();
        datePicker1 = new raven.datetime.component.date.DatePicker();
        panel1 = new com.k33ptoo.components.KGradientPanel();
        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        txtSearch = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        genre = new javax.swing.JComboBox<>();
        NiveauListe = new javax.swing.JComboBox<>();
        deliberer = new com.k33ptoo.components.KButton();
        btnClose = new javax.swing.JButton();
        btnFerme = new javax.swing.JButton();
        panel2 = new com.k33ptoo.components.KGradientPanel();
        btnSuppimer = new javax.swing.JButton();
        btnModifier = new javax.swing.JButton();
        result = new javax.swing.JLabel();
        effectif = new javax.swing.JLabel();
        plaquette = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        panel = new com.k33ptoo.components.KGradientPanel();
        scroll = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        affichenoty = new com.k33ptoo.components.KButton();

        jInternalFrame1.setVisible(true);

        javax.swing.GroupLayout jInternalFrame1Layout = new javax.swing.GroupLayout(jInternalFrame1.getContentPane());
        jInternalFrame1.getContentPane().setLayout(jInternalFrame1Layout);
        jInternalFrame1Layout.setHorizontalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jInternalFrame1Layout.setVerticalGroup(
            jInternalFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        setPreferredSize(new java.awt.Dimension(851, 591));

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

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Niveau :");

        genre.setBackground(new java.awt.Color(42, 53, 63));
        genre.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        genre.setForeground(new java.awt.Color(255, 255, 255));
        genre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Tous les étudiants inscrits", "Soutenance en attente", "Soutenance Auourd'hui", "Soutenance validée" }));
        genre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                genreActionPerformed(evt);
            }
        });

        NiveauListe.setBackground(new java.awt.Color(42, 53, 63));
        NiveauListe.setForeground(new java.awt.Color(255, 255, 255));
        NiveauListe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "L1", "L2", "L3", "M1", "M2" }));
        NiveauListe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NiveauListeActionPerformed(evt);
            }
        });

        deliberer.setForeground(new java.awt.Color(200, 200, 200));
        deliberer.setText("Déliberation");
        deliberer.setToolTipText("");
        deliberer.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        deliberer.setkBorderRadius(30);
        deliberer.setkEndColor(new java.awt.Color(0, 122, 255));
        deliberer.setkFillButton(false);
        deliberer.setkForeGround(new java.awt.Color(200, 200, 200));
        deliberer.setkHoverEndColor(new java.awt.Color(51, 51, 255));
        deliberer.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        deliberer.setkHoverStartColor(new java.awt.Color(51, 51, 255));
        deliberer.setkStartColor(new java.awt.Color(0, 122, 255));
        deliberer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delibererActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(kGradientPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NiveauListe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(deliberer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(genre, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(kGradientPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(10, 10, 10))
                    .addGroup(panel1Layout.createSequentialGroup()
                        .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(NiveauListe, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(genre, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(deliberer, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())))
        );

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

        panel2.setkBorderRadius(35);
        panel2.setkEndColor(new java.awt.Color(59, 72, 84));
        panel2.setkStartColor(new java.awt.Color(59, 72, 84));
        panel2.setOpaque(false);

        btnSuppimer.setBackground(new java.awt.Color(42, 53, 63));
        btnSuppimer.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnSuppimer.setForeground(new java.awt.Color(200, 200, 200));
        btnSuppimer.setText("Supprimer");
        btnSuppimer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnSuppimer.setFocusable(false);
        btnSuppimer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuppimerActionPerformed(evt);
            }
        });

        btnModifier.setBackground(new java.awt.Color(42, 53, 63));
        btnModifier.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        btnModifier.setForeground(new java.awt.Color(200, 200, 200));
        btnModifier.setText("Modifier");
        btnModifier.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnModifier.setFocusable(false);
        btnModifier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModifierActionPerformed(evt);
            }
        });

        result.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        result.setForeground(new java.awt.Color(255, 255, 255));
        result.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        result.setText("Effecif : ");

        effectif.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        effectif.setForeground(new java.awt.Color(0, 122, 255));
        effectif.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        effectif.setText("45");

        plaquette.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        plaquette.setForeground(new java.awt.Color(204, 204, 204));
        plaquette.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        jSeparator3.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panel2Layout = new javax.swing.GroupLayout(panel2);
        panel2.setLayout(panel2Layout);
        panel2Layout.setHorizontalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel2Layout.createSequentialGroup()
                        .addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(effectif, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 304, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addComponent(btnModifier, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnSuppimer, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        panel2Layout.setVerticalGroup(
            panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panel2Layout.createSequentialGroup()
                        .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(panel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(btnModifier, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(btnSuppimer, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(result)
                                .addComponent(effectif)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(plaquette, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jLabel3.setFont(new java.awt.Font("Franklin Gothic Book", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Soutenance");

        jSeparator1.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator1.setForeground(new java.awt.Color(255, 255, 255));

        panel.setkBorderRadius(40);
        panel.setkEndColor(new java.awt.Color(59, 72, 84));
        panel.setkStartColor(new java.awt.Color(59, 72, 84));
        panel.setOpaque(false);

        scroll.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        scroll.setFocusable(false);

        table.setBackground(new java.awt.Color(59, 72, 84));
        table.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "SELECT", "MATRICULE", "NOM ", "PRENOM", "NIVEAU", "PARCOURS", "Anne Universitaire"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false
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
            table.getColumnModel().getColumn(1).setPreferredWidth(110);
            table.getColumnModel().getColumn(1).setMaxWidth(110);
            table.getColumnModel().getColumn(2).setMinWidth(70);
            table.getColumnModel().getColumn(2).setPreferredWidth(170);
            table.getColumnModel().getColumn(3).setMinWidth(50);
            table.getColumnModel().getColumn(3).setPreferredWidth(120);
            table.getColumnModel().getColumn(4).setMinWidth(70);
            table.getColumnModel().getColumn(4).setPreferredWidth(70);
            table.getColumnModel().getColumn(4).setMaxWidth(70);
            table.getColumnModel().getColumn(5).setMinWidth(85);
            table.getColumnModel().getColumn(5).setPreferredWidth(90);
            table.getColumnModel().getColumn(6).setPreferredWidth(200);
        }

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll)
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap(14, Short.MAX_VALUE)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        affichenoty.setForeground(new java.awt.Color(220, 220, 220));
        affichenoty.setText("Afficher Notes Des Etudiants");
        affichenoty.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        affichenoty.setkBorderRadius(30);
        affichenoty.setkEndColor(new java.awt.Color(0, 122, 255));
        affichenoty.setkForeGround(new java.awt.Color(220, 220, 220));
        affichenoty.setkHoverEndColor(new java.awt.Color(0, 153, 153));
        affichenoty.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        affichenoty.setkHoverStartColor(new java.awt.Color(0, 122, 255));
        affichenoty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                affichenotyActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(panel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(316, 316, 316)
                        .addComponent(btnFerme, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(btnClose, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(affichenoty, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnFerme)
                    .addComponent(btnClose)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 17, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(7, 7, 7)
                .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(affichenoty, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtSearchFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtSearchFocusGained

        txtSearch.setCaretColor(new Color(200,200,200));
        if(!txtSearch.getText().equals("Recherche...")){
            String val = txtSearch.getText().trim();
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
        }
    }//GEN-LAST:event_txtSearchFocusLost

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
       searchData(txtSearch.getText().trim());
    }//GEN-LAST:event_txtSearchKeyReleased

    private void btnSuppimerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuppimerActionPerformed
        List<Soutenir> list = getSelectedData();
        if (!list.isEmpty()) {
            SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
                new SimpleModalBorder.Option("Supprimer", SimpleModalBorder.OK_OPTION)
            };
            String val = (list.size() > 1)? " ces " +list.size()+" Etudiants ? " : "cet Etudiant ?";
            String val2 = (list.size() > 1)?  +list.size()+ " Etudiants sont supprimés avec succées" : "Un Etudiant est supprimé avec succés";
            JLabel label = new JLabel("Voulez vous vraiment Supprimer " + val);
            label.setBorder(new EmptyBorder(5, 25, 5, 25));
            ModalDialog.showModal(this, new SimpleModalBorder(label, "Suppression d'Etudiant", options, (mc, i) -> {
                if (i == SimpleModalBorder.OK_OPTION) {
                    try {
                        for (Soutenir d : list) {
                            Control.supprimerEtudiantSoutenance(d);
                        }
                        loadData();
                        Notification notifie = new Notification(place, Notification.Type.SUCCESS, Notification.Location.TOP_CENTER, val2);
                        notifie.showNotification();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    //loadData();
                }
            }));
        }else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner quelque Etudiant à supprimer!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_btnSuppimerActionPerformed

    private void btnModifierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModifierActionPerformed
        FormulaireSoutenance form = new FormulaireSoutenance();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        List<Soutenir> list = getSelectedData(); //alaina le data lay selectionena de stockena liste iazy manana model ModelEmployee
        if (!list.isEmpty()) { // rehefa tsy vide
            if (list.size() == 1) { //  raha oatra element ray ihn le oselecitonena
                // size() : mi compter ny element anaty liste
                Soutenir data = list.get(0); // alaina le liste vo selectioné izay tsy maints ray ihny  =>  get(0) "commence par 0)
                String genreFiltre = genre.getSelectedItem().toString();
                String matr = data.getMatricule();
                EtudiantDB etu = new EtudiantDB();
                Etudiant donne = etu.ParMatricule(matr);
               form.loadDonnee(donne,data);
               if (genreFiltre.equals("Soutenance validée")){
                 form.ConvertiTrue();  
               }
                SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                    new SimpleModalBorder.Option("Cancel", SimpleModalBorder.CANCEL_OPTION),
                    new SimpleModalBorder.Option("Modifier", SimpleModalBorder.OK_OPTION)
                };
                ModalDialog.showModal(this, new SimpleModalBorder(form, "Modification du " + data.getMatricule(), options, (mc, i) -> {
                    if (i == SimpleModalBorder.OK_OPTION) {
                        if(!form.verifier()){
                            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Impossible d'ajouter avec ces informations invalide");
                            notifie.showNotification();
                           loadData();
                            return ;
                        }
                        try {
                            Soutenir dataEdit = form.getDonnee();
                           
                            if (dataEdit.getNote() == null){
                                Control.modifierAvantSoutenance(dataEdit);
                            }else{
                               Control.modifierApresSoutenance(dataEdit);
                            }
                           loadData();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                       // loadData();
                    } else if (i == SimpleModalBorder.OPENED) {
                        form.init();
                    }
                }));
            } else {
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Veuillez un seul Etudiant à modifier");
                notifie.showNotification();
            }
        } else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner un Etudiant pour modifier!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_btnModifierActionPerformed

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

    private void NiveauListeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NiveauListeActionPerformed
        if(!txtSearch.getText().equals("Recherche...")){
            searchData(txtSearch.getText().trim());
        }else{
             loadData();
        }
    }//GEN-LAST:event_NiveauListeActionPerformed

    private void delibererActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delibererActionPerformed
        String genreFiltre = genre.getSelectedItem().toString();
        if (genreFiltre.equals("Tous les étudiants inscrits") || genreFiltre.equals("Soutenance en attente") || genreFiltre.equals("Soutenance validée")){
             Notification notifie = new Notification(place, Notification.Type.INFO, Notification.Location.TOP_CENTER, "Diriger vers l'onglet soutenance Aujourd'hui pour Soumettre");
            notifie.showNotification();
            loadData();
            return;
        }
        
        DeliberationForm form = new DeliberationForm();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        List<Soutenir> list = getSelectedData(); //alaina le data lay selectionena de stockena liste iazy manana model ModelEmployee
        if (!list.isEmpty()) { // rehefa tsy vide
            if (list.size() == 1) { //  raha oatra element ray ihn le oselecitonena
                // size() : mi compter ny element anaty liste
                Soutenir data = list.get(0); // alaina le liste vo selectioné izay tsy maints ray ihny  =>  get(0) "commence par 0)
                String matr = data.getMatricule();
                EtudiantDB etu = new EtudiantDB();
                Etudiant donne = etu.ParMatricule(matr);
                form.loadDonnee(donne); // (ModelDB, model)
                SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                    new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
                    new SimpleModalBorder.Option("Soumettre", SimpleModalBorder.OK_OPTION)
                };
                ModalDialog.showModal(this, new SimpleModalBorder(form, "Validation d'un soutenance", options, (mc, i) -> {
                    if (i == SimpleModalBorder.OK_OPTION) {
                        if(!form.verifier()){
                            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Impossible d'ajouter avec ces informations invalide");
                            notifie.showNotification();
                           loadData();
                            return ;
                        }
                        try {
                            int note = form.getDonnee(); 
                            data.setNote(note);
                            Control.Deliberation(data);
                            
                           loadData();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                       // loadData();
                    } else if (i == SimpleModalBorder.OPENED) {
                        form.init();
                    }
                }));
            } else {
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Veuillez un seul Etudiant à soumettre");
                notifie.showNotification();
            }
        } else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner un Etudiant pour soumettre!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_delibererActionPerformed

    private void genreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_genreActionPerformed
        if(!txtSearch.getText().equals("Recherche...")){
            searchData(txtSearch.getText().trim());
        }else{
             loadData();
        }
    }//GEN-LAST:event_genreActionPerformed

    private void affichenotyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_affichenotyActionPerformed
        AfficheNote form = new AfficheNote();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);
        
         SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                    new SimpleModalBorder.Option("Fermer", SimpleModalBorder.OK_OPTION)
                };
                ModalDialog.showModal(this, new SimpleModalBorder(form, "Affichage des Notes", options, (mc, i) -> {
                    if (i == SimpleModalBorder.OK_OPTION) {
                            loadData();
                            return ;
                    }
                }));
    }//GEN-LAST:event_affichenotyActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> NiveauListe;
    private com.k33ptoo.components.KButton affichenoty;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnFerme;
    private javax.swing.JButton btnModifier;
    private javax.swing.JButton btnSuppimer;
    private raven.datetime.component.date.DatePicker datePicker;
    private raven.datetime.component.date.DatePicker datePicker1;
    private com.k33ptoo.components.KButton deliberer;
    private javax.swing.JLabel effectif;
    private javax.swing.JComboBox<String> genre;
    private javax.swing.JInternalFrame jInternalFrame1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator3;
    private com.k33ptoo.components.KGradientPanel kGradientPanel1;
    private com.k33ptoo.components.KGradientPanel panel;
    private com.k33ptoo.components.KGradientPanel panel1;
    private com.k33ptoo.components.KGradientPanel panel2;
    private javax.swing.JLabel plaquette;
    private javax.swing.JLabel result;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable table;
    private javax.swing.JTextField txtSearch;
    // End of variables declaration//GEN-END:variables

    

    
}
