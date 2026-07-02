package views.Soutenance;

import views.Professeur.*;
import views.Etudiant.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import model.Etudiant;
import model.Professeur;

public class DeliberationForm extends javax.swing.JPanel {


    public DeliberationForm() {
        initComponents();
        setFocusable(true);
        
        setOpaque(true);
    }

    public void init() {
      //  txtMatricule.grabFocus();
    }

    public void loadDonnee(Etudiant donnee){
        if (donnee != null){
            lbnote.setForeground(new Color(42, 53, 63));
            jSeparator2.setForeground(new Color(200,200,200));
            txtNote.setForeground(new Color(255,255,255));
            String nom = donnee.getNom()+ " " + donnee.getPrenom();
            
            txtMatricule.setText(donnee.getMatricule());
            txtNiveau.setText(donnee.getNiveau());
            txtParcours.setText(donnee.getParcours());
            txtNomPrenom.setText(nom);

        }
    }
    
    public boolean verifier(){
        if(txtNote.getText().trim().equals("Note") || !noteValide(txtNote.getText())){
            return false;
        }
        return true;
    }

    public int getDonnee(){
        int note = Integer.parseInt(txtNote.getText().trim());
        return note;
    }
    
       private boolean noteValide(String texte){
        try{
            int note = Integer.parseInt(texte);
            return note >=0 && note <= 20 && texte.matches("\\d{2}");
        }catch(Exception ex){
            return false;
        }
    } 
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        GrandPanel = new com.k33ptoo.components.KGradientPanel();
        txtNote = new javax.swing.JTextField();
        lbnote = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel3 = new javax.swing.JLabel();
        txtMatricule = new javax.swing.JLabel();
        txtNiveau = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtNomPrenom = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtParcours = new javax.swing.JLabel();

        setBackground(new java.awt.Color(42, 53, 63));

        GrandPanel.setBackground(new java.awt.Color(42, 53, 63));
        GrandPanel.setkBorderRadius(20);
        GrandPanel.setkEndColor(new java.awt.Color(42, 53, 63));
        GrandPanel.setkStartColor(new java.awt.Color(42, 53, 63));

        txtNote.setBackground(new java.awt.Color(42, 53, 63));
        txtNote.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtNote.setForeground(new java.awt.Color(154, 159, 165));
        txtNote.setText("Note");
        txtNote.setBorder(null);
        txtNote.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtNoteFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtNoteFocusLost(evt);
            }
        });

        lbnote.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbnote.setForeground(new java.awt.Color(42, 53, 63));
        lbnote.setText("Note");

        jSeparator2.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator2.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator2.setPreferredSize(new java.awt.Dimension(50, 15));

        jLabel3.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Matricule :");

        txtMatricule.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtMatricule.setForeground(new java.awt.Color(200, 200, 200));
        txtMatricule.setText("1888 H-F");

        txtNiveau.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtNiveau.setForeground(new java.awt.Color(200, 200, 200));
        txtNiveau.setText("L1");

        jLabel6.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Niveau :");

        txtNomPrenom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtNomPrenom.setForeground(new java.awt.Color(200, 200, 200));
        txtNomPrenom.setText("Matricule");

        jLabel8.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Nom :");

        jLabel9.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Parcours :");

        txtParcours.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtParcours.setForeground(new java.awt.Color(200, 200, 200));
        txtParcours.setText("IG");

        javax.swing.GroupLayout GrandPanelLayout = new javax.swing.GroupLayout(GrandPanel);
        GrandPanel.setLayout(GrandPanelLayout);
        GrandPanelLayout.setHorizontalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtMatricule, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNiveau, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtParcours, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtNomPrenom, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbnote, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtNote, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        GrandPanelLayout.setVerticalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, GrandPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtMatricule)
                    .addComponent(jLabel6)
                    .addComponent(txtNiveau)
                    .addComponent(jLabel9)
                    .addComponent(txtParcours))
                .addGap(26, 26, 26)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtNomPrenom))
                .addGap(18, 18, 18)
                .addComponent(lbnote)
                .addGap(7, 7, 7)
                .addComponent(txtNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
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

    private void txtNoteFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNoteFocusGained
        jSeparator2.setForeground(new Color(0, 122, 255));
        txtNote.setCaretColor(new Color(111,118,127));
        if(!txtNote.getText().equals("Note")){
            String val = txtNote.getText();
            txtNote.setText(val);
            txtNote.setForeground(new Color(255,255,255));
            lbnote.setForeground(new Color(111,118,127));

        }else{
            txtNote.setForeground(new Color(255,255,255));
            lbnote.setForeground(new Color(111,118,127));

            txtNote.setText("");
        }
    }//GEN-LAST:event_txtNoteFocusGained

    private void txtNoteFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNoteFocusLost
        jSeparator2.setForeground(new Color(200,200,200));
        if (String.valueOf(txtNote.getText()).isEmpty()){
            txtNote.setForeground(new Color(154, 159, 165));
            lbnote.setForeground(new Color(42, 53, 63));
            txtNote.setText("Note");
            jSeparator2.setForeground(new Color(111,118,127));
        }else{
            if (!txtNote.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
                txtNote.setForeground(new Color(255, 0, 0));
                jSeparator2.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator2.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtNoteFocusLost

    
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
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lbnote;
    private javax.swing.JLabel txtMatricule;
    private javax.swing.JLabel txtNiveau;
    private javax.swing.JLabel txtNomPrenom;
    private javax.swing.JTextField txtNote;
    private javax.swing.JLabel txtParcours;
    // End of variables declaration//GEN-END:variables
}
