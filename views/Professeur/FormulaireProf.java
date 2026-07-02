package views.Professeur;

import views.Etudiant.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import model.Etudiant;
import model.Professeur;

public class FormulaireProf extends javax.swing.JPanel {


    public FormulaireProf() {
        initComponents();
        setFocusable(true);
        
        setOpaque(true);
    }

    public void init() {
      //  txtMatricule.grabFocus();
    }

    public void loadDonnee(Professeur donnee){
        if (donnee != null){
            lbnom.setForeground(new Color(111,118,127));
            lbprenom.setForeground(new Color(111,118,127));
            
            jSeparator1.setForeground(new Color(200,200,200));
            jSeparator2.setForeground(new Color(200,200,200));

            txtNom.setForeground(new Color(255,255,255));
            txtPrenom.setForeground(new Color(255,255,255));
            
            txtNom.setText(donnee.getNom());
            txtPrenom.setText(donnee.getPrenom());
            txtCivilite.setSelectedItem(donnee.getCivilite());
            txtGrade.setSelectedItem(donnee.getGrage());
        }
    }
    
    public boolean verifier(){
        if(txtNom.getText().trim().equals("Nom") || txtNom.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
            lbnom.setForeground(new Color(111,118,127));
            jSeparator1.setForeground(Color.red);
            txtNom.setText("");
            return false;
        }else if(txtPrenom.getText().trim().equals("Prenom") || txtPrenom.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
            lbprenom.setForeground(new Color(111,118,127));
            jSeparator2.setForeground(Color.red);
            txtPrenom.setText("");
            return false;
        }
        return true;
    }

    public Professeur getDonnee(){
        String Nom = txtNom.getText().trim().toUpperCase();
        String Prenom = txtPrenom.getText().trim();
        String Civilite = txtCivilite.getSelectedItem().toString();
        String Grade = txtGrade.getSelectedItem().toString();
        return new Professeur(Nom, Prenom, Civilite, Grade);
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        GrandPanel = new com.k33ptoo.components.KGradientPanel();
        txtPrenom = new javax.swing.JTextField();
        lbprenom = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCivilite = new javax.swing.JComboBox<>();
        txtGrade = new javax.swing.JComboBox<>();
        jSeparator1 = new javax.swing.JSeparator();
        txtNom = new javax.swing.JTextField();
        lbnom = new javax.swing.JLabel();

        setBackground(new java.awt.Color(42, 53, 63));

        GrandPanel.setBackground(new java.awt.Color(42, 53, 63));
        GrandPanel.setkBorderRadius(20);
        GrandPanel.setkEndColor(new java.awt.Color(42, 53, 63));
        GrandPanel.setkStartColor(new java.awt.Color(42, 53, 63));

        txtPrenom.setBackground(new java.awt.Color(42, 53, 63));
        txtPrenom.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtPrenom.setForeground(new java.awt.Color(154, 159, 165));
        txtPrenom.setText("Prenom");
        txtPrenom.setBorder(null);
        txtPrenom.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtPrenomFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPrenomFocusLost(evt);
            }
        });

        lbprenom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbprenom.setForeground(new java.awt.Color(42, 53, 63));
        lbprenom.setText("Prenom");

        jSeparator2.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator2.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator2.setPreferredSize(new java.awt.Dimension(50, 15));

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Grade :");

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Civilité :");

        txtCivilite.setBackground(new java.awt.Color(42, 53, 63));
        txtCivilite.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        txtCivilite.setForeground(new java.awt.Color(255, 255, 255));
        txtCivilite.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mr", "Mlle", "Mme" }));

        txtGrade.setBackground(new java.awt.Color(42, 53, 63));
        txtGrade.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        txtGrade.setForeground(new java.awt.Color(255, 255, 255));
        txtGrade.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Professeur titulaire", "Maître de Conférences", "Assistant d’Enseignement Supérieur et de Recherche", "Docteur HDR", "Docteur en Informatique", "Doctorant en informatique" }));

        jSeparator1.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator1.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator1.setPreferredSize(new java.awt.Dimension(50, 15));

        txtNom.setBackground(new java.awt.Color(42, 53, 63));
        txtNom.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtNom.setForeground(new java.awt.Color(154, 159, 165));
        txtNom.setText("Nom");
        txtNom.setBorder(null);
        txtNom.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtNomFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNomFocusLost(evt);
            }
        });

        lbnom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbnom.setForeground(new java.awt.Color(42, 53, 63));
        lbnom.setText("Nom");

        javax.swing.GroupLayout GrandPanelLayout = new javax.swing.GroupLayout(GrandPanel);
        GrandPanel.setLayout(GrandPanelLayout);
        GrandPanelLayout.setHorizontalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(txtCivilite, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(txtGrade, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbnom, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbprenom, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(txtPrenom, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 322, Short.MAX_VALUE)
                                .addComponent(jSeparator2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNom)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        GrandPanelLayout.setVerticalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, GrandPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(lbnom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbprenom)
                .addGap(7, 7, 7)
                .addComponent(txtPrenom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCivilite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtGrade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(61, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(GrandPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(GrandPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtPrenomFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPrenomFocusGained
        jSeparator2.setForeground(new Color(0, 122, 255));
        txtPrenom.setCaretColor(new Color(111,118,127));
        if(!txtPrenom.getText().equals("Prenom")){
            String val = txtPrenom.getText();
            txtPrenom.setText(val);
            txtPrenom.setForeground(new Color(255,255,255));
            lbprenom.setForeground(new Color(111,118,127));

        }else{
            txtPrenom.setForeground(new Color(255,255,255));
            lbprenom.setForeground(new Color(111,118,127));

            txtPrenom.setText("");
        }
    }//GEN-LAST:event_txtPrenomFocusGained

    private void txtPrenomFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPrenomFocusLost
        jSeparator2.setForeground(new Color(200,200,200));
        if (String.valueOf(txtPrenom.getText()).isEmpty()){
            txtPrenom.setForeground(new Color(154, 159, 165));
            lbprenom.setForeground(new Color(42, 53, 63));
            txtPrenom.setText("Prenom");
            jSeparator2.setForeground(new Color(111,118,127));
        }else{
            if (txtPrenom.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
                txtPrenom.setForeground(new Color(255, 0, 0));
                jSeparator2.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator2.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtPrenomFocusLost

    private void txtNomFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomFocusGained
        jSeparator1.setForeground(new Color(0, 122, 255));
        txtNom.setCaretColor(new Color(111,118,127));
        if(!txtNom.getText().equals("Nom")){
            String val = txtNom.getText();
            txtNom.setText(val);
            txtNom.setForeground(new Color(255,255,255));
            lbnom.setForeground(new Color(111,118,127));

        }else{
            txtNom.setForeground(new Color(255,255,255));
            lbnom.setForeground(new Color(111,118,127));

            txtNom.setText("");
        }
    }//GEN-LAST:event_txtNomFocusGained

    private void txtNomFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNomFocusLost
        jSeparator1.setForeground(new Color(200,200,200));
        if (String.valueOf(txtNom.getText()).isEmpty()){
            txtNom.setForeground(new Color(154, 159, 165));
            lbnom.setForeground(new Color(42, 53, 63));
            txtNom.setText("Nom");
            jSeparator1.setForeground(new Color(111,118,127));
        }else{
            if (txtNom.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
                txtNom.setForeground(new Color(255, 0, 0));
                jSeparator1.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator1.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtNomFocusLost

    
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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lbnom;
    private javax.swing.JLabel lbprenom;
    private javax.swing.JComboBox<String> txtCivilite;
    private javax.swing.JComboBox<String> txtGrade;
    private javax.swing.JTextField txtNom;
    private javax.swing.JTextField txtPrenom;
    // End of variables declaration//GEN-END:variables
}
