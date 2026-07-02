package views.Soutenance;

import AppMain.AppMain;
import Controller.SoutenirController;
import com.formdev.flatlaf.FlatClientProperties;
import views.Etudiant.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import model.DB_CRUD.DBConnexion;
import model.DB_CRUD.SoutenirDB;
import model.Etudiant;
import model.EtudiantNote;
import model.Professeur;
import raven.modal.ModalDialog;
import raven.modal.Toast;
import raven.modal.option.BorderOption;
import raven.popup.GlassPanePopup;

public class AfficheNote extends javax.swing.JPanel {

    AppMain place = new AppMain();
    private SoutenirDB affiche = new SoutenirDB();
    public AfficheNote() {
        initComponents();
        setFocusable(true);
        setOpaque(true);
        init();
    }
    private void init() {
        GlassPanePopup.install(place);
        datePicker1.setCloseAfterSelected(true);
        datePicker1.setEditor(date1);
        datePicker1.setSelectedDate(LocalDate.now());
        datePicker2.setCloseAfterSelected(true);
        datePicker2.setEditor(date2);
        datePicker2.setSelectedDate(LocalDate.now());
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
            String filtre = NiveauListe.getSelectedItem().toString();
            LocalDate datePremier = datePicker1.isDateSelected() ? Date.valueOf(datePicker1.getSelectedDate()).toLocalDate() : LocalDate.now();
            LocalDate dateSecond = datePicker2.isDateSelected() ? Date.valueOf(datePicker2.getSelectedDate()).toLocalDate() : LocalDate.now();
       
            List<EtudiantNote> lista = affiche.NoteEtudiant(filtre,datePremier,dateSecond);
            
            if (lista != null){
                for (EtudiantNote d : lista) {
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


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datePicker1 = new raven.datetime.component.date.DatePicker();
        datePicker2 = new raven.datetime.component.date.DatePicker();
        kButton1 = new com.k33ptoo.components.KButton();
        GrandPanel = new com.k33ptoo.components.KGradientPanel();
        panel = new com.k33ptoo.components.KGradientPanel();
        scroll = new javax.swing.JScrollPane();
        table = new javax.swing.JTable();
        panel1 = new com.k33ptoo.components.KGradientPanel();
        jLabel2 = new javax.swing.JLabel();
        NiveauListe = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        date1 = new javax.swing.JFormattedTextField();
        date2 = new javax.swing.JFormattedTextField();
        kButton2 = new com.k33ptoo.components.KButton();
        plaquette = new javax.swing.JLabel();

        kButton1.setText("kButton1");

        setBackground(new java.awt.Color(42, 53, 63));

        GrandPanel.setBackground(new java.awt.Color(42, 53, 63));
        GrandPanel.setkBorderRadius(20);
        GrandPanel.setkEndColor(new java.awt.Color(42, 53, 63));
        GrandPanel.setkStartColor(new java.awt.Color(42, 53, 63));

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
                "SELECT", "MATRICULE", "NOM ", "NOTE"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Boolean.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                true, false, false, false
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
            table.getColumnModel().getColumn(1).setMinWidth(100);
            table.getColumnModel().getColumn(1).setPreferredWidth(110);
            table.getColumnModel().getColumn(1).setMaxWidth(100);
            table.getColumnModel().getColumn(3).setMinWidth(100);
            table.getColumnModel().getColumn(3).setPreferredWidth(100);
            table.getColumnModel().getColumn(3).setMaxWidth(100);
        }

        javax.swing.GroupLayout panelLayout = new javax.swing.GroupLayout(panel);
        panel.setLayout(panelLayout);
        panelLayout.setHorizontalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scroll, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelLayout.setVerticalGroup(
            panelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        panel1.setkBorderRadius(35);
        panel1.setkEndColor(new java.awt.Color(59, 72, 84));
        panel1.setkStartColor(new java.awt.Color(59, 72, 84));
        panel1.setOpaque(false);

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

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Deuxième Date");

        jLabel3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Première Date");

        date1.setBackground(new java.awt.Color(59, 72, 84));
        date1.setForeground(new java.awt.Color(255, 255, 255));
        date1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        date1.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                date1FocusGained(evt);
            }
        });
        date1.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                date1InputMethodTextChanged(evt);
            }
        });
        date1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date1ActionPerformed(evt);
            }
        });
        date1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                date1KeyReleased(evt);
            }
        });

        date2.setBackground(new java.awt.Color(59, 72, 84));
        date2.setForeground(new java.awt.Color(255, 255, 255));
        date2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        date2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                date2FocusGained(evt);
            }
        });
        date2.addInputMethodListener(new java.awt.event.InputMethodListener() {
            public void caretPositionChanged(java.awt.event.InputMethodEvent evt) {
            }
            public void inputMethodTextChanged(java.awt.event.InputMethodEvent evt) {
                date2InputMethodTextChanged(evt);
            }
        });
        date2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date2ActionPerformed(evt);
            }
        });
        date2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                date2KeyReleased(evt);
            }
        });

        kButton2.setText("Afficher");
        kButton2.setkBorderRadius(30);
        kButton2.setkEndColor(new java.awt.Color(0, 122, 255));
        kButton2.setkFillButton(false);
        kButton2.setkForeGround(new java.awt.Color(200, 200, 200));
        kButton2.setkHoverEndColor(new java.awt.Color(0, 122, 255));
        kButton2.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        kButton2.setkHoverStartColor(new java.awt.Color(0, 122, 255));
        kButton2.setkStartColor(new java.awt.Color(0, 122, 255));
        kButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                kButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panel1Layout = new javax.swing.GroupLayout(panel1);
        panel1.setLayout(panel1Layout);
        panel1Layout.setHorizontalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(date2)
                    .addComponent(NiveauListe, 0, 111, Short.MAX_VALUE)
                    .addComponent(date1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 80, Short.MAX_VALUE)
                .addComponent(kButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
        );
        panel1Layout.setVerticalGroup(
            panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(NiveauListe, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(kButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(date2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addGroup(panel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(date1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(11, Short.MAX_VALUE))
        );

        plaquette.setFont(new java.awt.Font("Century Gothic", 2, 12)); // NOI18N
        plaquette.setForeground(new java.awt.Color(200, 200, 200));
        plaquette.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout GrandPanelLayout = new javax.swing.GroupLayout(GrandPanel);
        GrandPanel.setLayout(GrandPanelLayout);
        GrandPanelLayout.setHorizontalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(panel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 267, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        GrandPanelLayout.setVerticalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(panel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(plaquette, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GrandPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GrandPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void NiveauListeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NiveauListeActionPerformed
         loadData();
    }//GEN-LAST:event_NiveauListeActionPerformed

    private void date1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date1ActionPerformed
        loadData();
    }//GEN-LAST:event_date1ActionPerformed

    private void date2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date2ActionPerformed
        loadData();
    }//GEN-LAST:event_date2ActionPerformed

    private void date1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_date1KeyReleased
        loadData();

    }//GEN-LAST:event_date1KeyReleased

    private void date2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_date2KeyReleased
        loadData();

    }//GEN-LAST:event_date2KeyReleased

    private void date1FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_date1FocusGained
        loadData();
    }//GEN-LAST:event_date1FocusGained

    private void date2FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_date2FocusGained
        loadData();
    }//GEN-LAST:event_date2FocusGained

    private void date1InputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_date1InputMethodTextChanged
        loadData();
    }//GEN-LAST:event_date1InputMethodTextChanged

    private void date2InputMethodTextChanged(java.awt.event.InputMethodEvent evt) {//GEN-FIRST:event_date2InputMethodTextChanged
        loadData();
    }//GEN-LAST:event_date2InputMethodTextChanged

    private void kButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_kButton2ActionPerformed
        loadData();
    }//GEN-LAST:event_kButton2ActionPerformed

    
    @Override
    public void paint(Graphics grphcs) {
        Graphics2D g2 = (Graphics2D) grphcs.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int width = getWidth();
        int height = getHeight();
        g2.setColor(getBackground());
        g2.fillRoundRect(0, 0, width, height, 15, 15);
        g2.dispose();
        super.paint(grphcs);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.k33ptoo.components.KGradientPanel GrandPanel;
    private javax.swing.JComboBox<String> NiveauListe;
    private javax.swing.JFormattedTextField date1;
    private javax.swing.JFormattedTextField date2;
    private raven.datetime.component.date.DatePicker datePicker1;
    private raven.datetime.component.date.DatePicker datePicker2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private com.k33ptoo.components.KButton kButton1;
    private com.k33ptoo.components.KButton kButton2;
    private com.k33ptoo.components.KGradientPanel panel;
    private com.k33ptoo.components.KGradientPanel panel1;
    private javax.swing.JLabel plaquette;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable table;
    // End of variables declaration//GEN-END:variables
}
