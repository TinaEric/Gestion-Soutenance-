package views.Etudiant;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import model.Etudiant;

public class Formulaire extends javax.swing.JPanel {


    public Formulaire() {
        initComponents();
        setFocusable(true);
        
        setOpaque(true);
    }

    public void init() {
      //  txtMatricule.grabFocus();
    }

    public void loadDonnee(Etudiant donnee){
        if (donnee != null){
            lbmatricule.setForeground(new Color(111,118,127));
            lbnom.setForeground(new Color(111,118,127));
            lbprenom.setForeground(new Color(111,118,127));
            lbemail.setForeground(new Color(111,118,127));
            
            jSeparator1.setForeground(new Color(200,200,200));
            jSeparator2.setForeground(new Color(200,200,200));
            jSeparator3.setForeground(new Color(200,200,200));
            jSeparator40.setForeground(new Color(200,200,200));
            
            txtMatricule.setForeground(new Color(255,255,255));
            txtNom.setForeground(new Color(255,255,255));
            txtPrenom.setForeground(new Color(255,255,255));
            txtEmail.setForeground(new Color(255,255,255));
            
            txtMatricule.setText(donnee.getMatricule());
            
            txtNom.setText(donnee.getNom());
            txtPrenom.setText(donnee.getPrenom());
            txtEmail.setText(donnee.getEmail());
            txtNiveau.setSelectedItem(donnee.getNiveau());
            txtParcours.setSelectedItem(donnee.getParcours());
        }
    }
    
    public boolean verifier(){
        String regex = "^\\d{4}\\s?[A-Za-z]-[A-Za-z]$";
        String matricule = txtMatricule.getText().trim();
        if(!matricule.matches(regex) && !txtMatricule.getText().equals("Matricule")) {
            txtMatricule.setForeground(Color.red);
            lbmatricule.setForeground(new Color(111,118,127));
            jSeparator40.setForeground(Color.red);
            return false;
        }else if(txtMatricule.getText().equals("Matricule")){
            lbmatricule.setForeground(new Color(111,118,127));
            jSeparator40.setForeground(Color.red);
            txtMatricule.setText("");
            return false;
        }else if(txtNom.getText().trim().equals("Nom") || txtNom.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
            lbnom.setForeground(new Color(111,118,127));
            jSeparator1.setForeground(Color.red);
            txtNom.setText("");
            return false;
        }else if(txtPrenom.getText().trim().equals("Prenom") || txtPrenom.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
            lbprenom.setForeground(new Color(111,118,127));
            jSeparator2.setForeground(Color.red);
            txtPrenom.setText("");
            return false;
        }else if(txtEmail.getText().trim().equals("Email") || !txtEmail.getText().contains("@gmail.com")){
            lbemail.setForeground(new Color(111,118,127));
            jSeparator3.setForeground(Color.red);
            txtEmail.setText("");
            return false;
        }
        return true;
    }

    public Etudiant getDonnee(){
        String precedent = txtMatricule.getText().trim().replaceAll("\\D+","");
        String matricule = precedent + " H-F";
        String Nom = txtNom.getText().trim().toUpperCase();
        String Prenom = txtPrenom.getText().trim();
        String Email = txtEmail.getText().trim();
        String Niveau = txtNiveau.getSelectedItem().toString();
        String Parcours = txtParcours.getSelectedItem().toString();
        return new Etudiant(matricule, Nom, Prenom, Niveau, Parcours, Email);
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        GrandPanel = new com.k33ptoo.components.KGradientPanel();
        lbmatricule = new javax.swing.JLabel();
        txtMatricule = new javax.swing.JTextField();
        jSeparator40 = new javax.swing.JSeparator();
        txtPrenom = new javax.swing.JTextField();
        lbprenom = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        lbemail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNiveau = new javax.swing.JComboBox<>();
        txtParcours = new javax.swing.JComboBox<>();
        jSeparator1 = new javax.swing.JSeparator();
        txtNom = new javax.swing.JTextField();
        lbnom = new javax.swing.JLabel();

        setBackground(new java.awt.Color(42, 53, 63));

        GrandPanel.setBackground(new java.awt.Color(42, 53, 63));
        GrandPanel.setkBorderRadius(20);
        GrandPanel.setkEndColor(new java.awt.Color(42, 53, 63));
        GrandPanel.setkStartColor(new java.awt.Color(42, 53, 63));

        lbmatricule.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbmatricule.setForeground(new java.awt.Color(42, 53, 63));
        lbmatricule.setText("Matricule");

        txtMatricule.setBackground(new java.awt.Color(42, 53, 63));
        txtMatricule.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtMatricule.setForeground(new java.awt.Color(154, 159, 165));
        txtMatricule.setText("Matricule");
        txtMatricule.setBorder(null);
        txtMatricule.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtMatriculeFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtMatriculeFocusLost(evt);
            }
        });

        jSeparator40.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator40.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator40.setPreferredSize(new java.awt.Dimension(50, 15));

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

        lbemail.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbemail.setForeground(new java.awt.Color(42, 53, 63));
        lbemail.setText("Email");

        txtEmail.setBackground(new java.awt.Color(42, 53, 63));
        txtEmail.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(154, 159, 165));
        txtEmail.setText("Email");
        txtEmail.setBorder(null);
        txtEmail.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtEmailFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtEmailFocusLost(evt);
            }
        });

        jSeparator3.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator3.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator3.setPreferredSize(new java.awt.Dimension(50, 15));

        jLabel1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Parcours :");

        jLabel2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Niveau :");

        txtNiveau.setBackground(new java.awt.Color(42, 53, 63));
        txtNiveau.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        txtNiveau.setForeground(new java.awt.Color(255, 255, 255));
        txtNiveau.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "L1", "L2", "L3", "M1", "M2" }));

        txtParcours.setBackground(new java.awt.Color(42, 53, 63));
        txtParcours.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        txtParcours.setForeground(new java.awt.Color(255, 255, 255));
        txtParcours.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "GB", "SR", "IG" }));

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
                .addContainerGap(82, Short.MAX_VALUE)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, GrandPanelLayout.createSequentialGroup()
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(7, 7, 7)
                            .addComponent(txtNiveau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(0, 0, 0)
                            .addComponent(txtParcours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(txtPrenom, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbemail, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtEmail, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbprenom, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(txtNom, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(GrandPanelLayout.createSequentialGroup()
                            .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtMatricule, javax.swing.GroupLayout.DEFAULT_SIZE, 107, Short.MAX_VALUE)
                                .addComponent(jSeparator40, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbmatricule, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGap(123, 123, 123)))
                    .addComponent(lbnom, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(82, 82, 82))
        );
        GrandPanelLayout.setVerticalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, GrandPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbmatricule)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMatricule, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator40, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lbnom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbprenom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPrenom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbemail)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNiveau, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtParcours, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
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

    private void txtMatriculeFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtMatriculeFocusGained
        jSeparator40.setForeground(new Color(0, 122, 255));
        txtMatricule.setCaretColor(new Color(111,118,127));
        if(!txtMatricule.getText().equals("Matricule")){
            String val = txtMatricule.getText();
            txtMatricule.setText(val);
            txtMatricule.setForeground(new Color(255,255,255));
            lbmatricule.setForeground(new Color(111,118,127));

        }else{
            txtMatricule.setForeground(new Color(255,255,255));
            lbmatricule.setForeground(new Color(111,118,127));
            txtMatricule.setText("");
        }
    }//GEN-LAST:event_txtMatriculeFocusGained

    private void txtMatriculeFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtMatriculeFocusLost
        jSeparator40.setForeground(new Color(200,200,200));
        if (String.valueOf(txtMatricule.getText()).isEmpty()){
            txtMatricule.setForeground(new Color(154, 159, 165));
            lbmatricule.setForeground(new Color(42, 53, 63));
            txtMatricule.setText("Matricule");
            jSeparator40.setForeground(new Color(111,118,127));
        }else{
            String regex = "^\\d{4}\\s?[A-Za-z]-[A-Za-z]$";
            String matricule = txtMatricule.getText().trim();
            if(!matricule.matches(regex)) {
                txtMatricule.setForeground(Color.red);
                lbmatricule.setForeground(new Color(111,118,127));
                jSeparator40.setForeground(Color.red);
            }
            else{
                jSeparator40.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtMatriculeFocusLost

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

    private void txtEmailFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEmailFocusGained
        jSeparator3.setForeground(new Color(0, 122, 255));
        txtEmail.setCaretColor(new Color(111,118,127));
        if(!txtEmail.getText().equals("Email")){
            String val = txtEmail.getText();
            txtEmail.setText(val);
            txtEmail.setForeground(new Color(255,255,255));
            lbemail.setForeground(new Color(111,118,127));

        }else{
            txtEmail.setForeground(new Color(255,255,255));
            lbemail.setForeground(new Color(111,118,127));

            txtEmail.setText("");
        }
    }//GEN-LAST:event_txtEmailFocusGained

    private void txtEmailFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtEmailFocusLost
        jSeparator3.setForeground(new Color(200,200,200));
        if (String.valueOf(txtEmail.getText()).isEmpty()){
            txtEmail.setForeground(new Color(154, 159, 165));
            lbemail.setForeground(new Color(42, 53, 63));
            txtEmail.setText("Email");
            jSeparator3.setForeground(new Color(111,118,127));
        }else{
            if(!txtEmail.getText().contains("@gmail.com")){
                txtEmail.setForeground(new Color(255, 0, 0));
                jSeparator3.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator3.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtEmailFocusLost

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
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator40;
    private javax.swing.JLabel lbemail;
    private javax.swing.JLabel lbmatricule;
    private javax.swing.JLabel lbnom;
    private javax.swing.JLabel lbprenom;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtMatricule;
    private javax.swing.JComboBox<String> txtNiveau;
    private javax.swing.JTextField txtNom;
    private javax.swing.JComboBox<String> txtParcours;
    private javax.swing.JTextField txtPrenom;
    // End of variables declaration//GEN-END:variables
}
