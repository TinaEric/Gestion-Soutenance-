
package views.Etudiant;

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
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import model.DB_CRUD.DBConnexion;
import model.Etudiant;
import raven.modal.ModalDialog;
import raven.modal.Toast;
//import raven.modal.Toast;
import raven.modal.component.SimpleModalBorder;
import raven.modal.option.BorderOption;
import raven.popup.DefaultOption;
import raven.popup.GlassPanePopup;
import raven.popup.component.SimplePopupBorder;
import raven.toast.Notifications;
import views.Soutenance.FormulaireSoutenance;


public class FormEtudiant extends javax.swing.JPanel {

     AppMain place = new AppMain();
     private EtudiantController Control = new EtudiantController();
     
    public FormEtudiant() {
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
            
            String niveauFiltre = NiveauListe.getSelectedItem().toString();
            List<Etudiant> lista = Control.afficherTousEtudiant(niveauFiltre);
            effectif.setText(Integer.toString(Control.effectifEtudiant(niveauFiltre)));
            result.setText("Effectif :");
            if (lista != null){
                for (Etudiant d : lista) {
                    model.addRow(d.toTableRow());
                }
            }
            if (model.getRowCount() == 0){
                plaquette.setText("Aucun Etudiant trouvé pour le moment!");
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
            String niveauFiltre = NiveauListe.getSelectedItem().toString();
            List<Etudiant> lista = Control.rechercheEtudiant(search,niveauFiltre);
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
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel = new com.k33ptoo.components.KGradientPanel();
        scroll = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        panel1 = new com.k33ptoo.components.KGradientPanel();
        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        txtSearch = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        NiveauListe = new javax.swing.JComboBox<>();
        Editer = new javax.swing.JButton();
        Add = new javax.swing.JButton();
        Delete = new javax.swing.JButton();
        BtnSoutenir = new com.k33ptoo.components.KButton();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jSeparator2 = new javax.swing.JSeparator();
        btnClose = new javax.swing.JButton();
        btnFerme = new javax.swing.JButton();
        result = new javax.swing.JLabel();
        effectif = new javax.swing.JLabel();
        jSeparator3 = new javax.swing.JSeparator();
        plaquette = new javax.swing.JLabel();

        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(851, 591));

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
                "SELECT", "MATRICULE", "NOM ", "PRENOM", "NIVEAU", "PARCOURS", "EMAIL", "id", "INSCRIT"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false, false, false, false, false, false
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
            table.getColumnModel().getColumn(5).setResizable(false);
            table.getColumnModel().getColumn(5).setPreferredWidth(90);
            table.getColumnModel().getColumn(6).setPreferredWidth(200);
            table.getColumnModel().getColumn(7).setMinWidth(0);
            table.getColumnModel().getColumn(7).setPreferredWidth(0);
            table.getColumnModel().getColumn(7).setMaxWidth(0);
        }

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll)
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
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

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Niveau :");

        NiveauListe.setBackground(new java.awt.Color(42, 53, 63));
        NiveauListe.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        NiveauListe.setForeground(new java.awt.Color(255, 255, 255));
        NiveauListe.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "L1", "L2", "L3", "M1", "M2" }));
        NiveauListe.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        NiveauListe.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NiveauListeActionPerformed(evt);
            }
        });

        Editer.setBackground(new java.awt.Color(59, 72, 84));
        Editer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/editer.png"))); // NOI18N
        Editer.setBorder(null);
        Editer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EditerActionPerformed(evt);
            }
        });

        Add.setBackground(new java.awt.Color(59, 72, 84));
        Add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/ajouter.png"))); // NOI18N
        Add.setBorder(null);
        Add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddActionPerformed(evt);
            }
        });

        Delete.setBackground(new java.awt.Color(59, 72, 84));
        Delete.setIcon(new javax.swing.ImageIcon(getClass().getResource("/views/imageIcone/supprimer.png"))); // NOI18N
        Delete.setBorder(null);
        Delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteActionPerformed(evt);
            }
        });

        BtnSoutenir.setText("Soutenir");
        BtnSoutenir.setFont(new java.awt.Font("Segoe Print", 0, 14)); // NOI18N
        BtnSoutenir.setkBackGroundColor(new java.awt.Color(59, 72, 84));
        BtnSoutenir.setkBorderRadius(30);
        BtnSoutenir.setkEndColor(new java.awt.Color(0, 122, 255));
        BtnSoutenir.setkFillButton(false);
        BtnSoutenir.setkHoverEndColor(new java.awt.Color(0, 122, 255));
        BtnSoutenir.setkHoverForeGround(new java.awt.Color(14, 161, 78));
        BtnSoutenir.setkHoverStartColor(new java.awt.Color(0, 122, 255));
        BtnSoutenir.setkPressedColor(new java.awt.Color(255, 0, 255));
        BtnSoutenir.setkStartColor(new java.awt.Color(0, 122, 255));
        BtnSoutenir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSoutenirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(kGradientPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NiveauListe, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(47, 47, 47)
                .addComponent(Add)
                .addGap(18, 18, 18)
                .addComponent(Editer)
                .addGap(18, 18, 18)
                .addComponent(Delete)
                .addGap(47, 47, 47)
                .addComponent(BtnSoutenir, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnSoutenir, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kGradientPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Add, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Editer, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Delete, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(10, 10, 10))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NiveauListe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel3.setFont(new java.awt.Font("Franklin Gothic Book", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("ETUDIANT");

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

        result.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        result.setForeground(new java.awt.Color(255, 255, 255));
        result.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        result.setText("Effecif : ");

        effectif.setFont(new java.awt.Font("Century Gothic", 1, 14)); // NOI18N
        effectif.setForeground(new java.awt.Color(0, 122, 255));
        effectif.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        effectif.setText("45");

        jSeparator3.setBackground(new java.awt.Color(255, 255, 255));
        jSeparator3.setForeground(new java.awt.Color(255, 255, 255));

        plaquette.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        plaquette.setForeground(new java.awt.Color(204, 204, 204));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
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
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(10, 10, 10))
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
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
                    .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(result, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(effectif, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(0, 0, 0)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8))
        );
    }// </editor-fold>//GEN-END:initComponents

    
    private List<Etudiant> getSelectedData() {
        List<Etudiant> list = new ArrayList<>();
        for (int i = 0; i < table.getRowCount(); i++) {
            if ((boolean) table.getValueAt(i, 0)) {   
                Object obj = table.getValueAt(i, 7);
                Etudiant data = new Etudiant(Integer.parseInt(obj.toString()),table.getValueAt(i, 1).toString(), table.getValueAt(i, 2).toString(), table.getValueAt(i, 3).toString(), table.getValueAt(i, 4).toString(), table.getValueAt(i, 5).toString(), table.getValueAt(i, 6).toString());
                list.add(data);
            }
        }
        return list;
    }
    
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

    private void txtSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSearchKeyReleased
        searchData(txtSearch.getText().trim());
    }//GEN-LAST:event_txtSearchKeyReleased

    private void NiveauListeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NiveauListeActionPerformed
        if(!txtSearch.getText().equals("Recherche...")){
            searchData(txtSearch.getText().trim());
        }else{
             loadData();
        }
    }//GEN-LAST:event_NiveauListeActionPerformed

    private void EditerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EditerActionPerformed
         Formulaire form = new Formulaire();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        List<Etudiant> list = getSelectedData(); //alaina le data lay selectionena de stockena liste iazy manana model ModelEmployee
        if (!list.isEmpty()) { // rehefa tsy vide 
            if (list.size() == 1) { //  raha oatra element ray ihn le oselecitonena
                // size() : mi compter ny element anaty liste
                Etudiant data = list.get(0); // alaina le liste vo selectioné izay tsy maints ray ihny  =>  get(0) "commence par 0)
                int id = data.getIdEtudiant();
                String matr = data.getMatricule();
                form.loadDonnee(data); // (ModelDB, model)
                SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                    new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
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
                                Etudiant dataEdit = form.getDonnee(); //recuperation des données du formulaire
                                dataEdit.setIdEtudiant(id);
                                if (dataEdit.getMatricule().equals(matr)){
                                    Control.modifierEtudiantSansMatricule(dataEdit);
                                }else{
                                    Control.modifierEtudiant(dataEdit);
                                }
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
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Veuillez Séléctionner un seul Etudiant à modifier");
                notifie.showNotification();
            }
        } else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner un Etudiant pour modifier!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_EditerActionPerformed

    private void AddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddActionPerformed
                Formulaire form = new Formulaire();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
            new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
            new SimpleModalBorder.Option("Ajouter", SimpleModalBorder.OK_OPTION)
        };
        SimpleModalBorder modal = new SimpleModalBorder(form,"Nouveau Etudiant",options,((mc, i) -> {
            if (i == SimpleModalBorder.OK_OPTION) {
                    if(!form.verifier()){
                        Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Impossible d'ajouter avec ces informations invalide");
                        notifie.showNotification();
                        loadData();
                        return ;
                    }
                    try {
                        Control.ajouterEtudiant(form.getDonnee()); // ajouter dans BD
                    
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    loadData();
                } else if (i == SimpleModalBorder.OPENED) {
                    form.init();
            }
        }));
        
        ModalDialog.showModal(this,modal);
    }//GEN-LAST:event_AddActionPerformed

    private void DeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteActionPerformed
        List<Etudiant> list = getSelectedData();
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
                            for (Etudiant d : list) {
                                Control.supprimerEtudiant(d.getMatricule());  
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
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner quelque Etudiant à supprimer!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_DeleteActionPerformed

    private void BtnSoutenirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSoutenirActionPerformed
        FormulaireSoutenance form = new FormulaireSoutenance();
        form.setBackground(new Color(42, 53, 63));
        form.setOpaque(true);

        List<Etudiant> list = getSelectedData(); 
        if (!list.isEmpty()) { 
            if (list.size() == 1) { 
                Etudiant data = list.get(0);
                form.loadDonnee(data,null);
                SimpleModalBorder.Option[] options = new SimpleModalBorder.Option[]{
                    new SimpleModalBorder.Option("Annuler", SimpleModalBorder.CANCEL_OPTION),
                    new SimpleModalBorder.Option("Soutenir", SimpleModalBorder.OK_OPTION)
                };
                ModalDialog.showModal(this, new SimpleModalBorder(form, "Inscripetion à soutenir", options, (mc, i) -> {
                        if (i == SimpleModalBorder.OK_OPTION) {
                            try {
                                if(!form.verifier()){
                                    Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Impossible d'ajouter avec ces informations invalide");
                                    notifie.showNotification();
                                    loadData();
                                    return ;
                                }
                                SoutenirController service = new SoutenirController();
                                service.ajouterEtudiantSoutenir(form.getDonnee());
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
                Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Veuillez Séléctionner un seul Etudiant à soutenir");
                notifie.showNotification();
            }
        } else {
            Notification notifie = new Notification(place, Notification.Type.WARNING, Notification.Location.TOP_CENTER, "Séléctionner un Etudiant pour Soutenir!");
            notifie.showNotification();
        }
    }//GEN-LAST:event_BtnSoutenirActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Add;
    private com.k33ptoo.components.KButton BtnSoutenir;
    private javax.swing.JButton Delete;
    private javax.swing.JButton Editer;
    private javax.swing.JComboBox<String> NiveauListe;
    private javax.swing.JButton btnClose;
    private javax.swing.JButton btnFerme;
    private javax.swing.JLabel effectif;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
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
