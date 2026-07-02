package views.Organisme;

import views.Etudiant.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import javax.swing.SwingUtilities;
import model.Etudiant;
import model.Organisme;

public class FormulaireOrg extends javax.swing.JPanel {


    public FormulaireOrg() {
        initComponents();
        setFocusable(true);
        setOpaque(true);
    }

    public void init() {
      //  txtMatricule.grabFocus();
    }

    public void loadDonnee(Organisme donnee){
        if (donnee != null){
            lbnom.setForeground(new Color(111,118,127));
            lbprenom.setForeground(new Color(111,118,127));
 
            jSeparator1.setForeground(new Color(200,200,200));
            jSeparator2.setForeground(new Color(200,200,200));

            txtDesign.setForeground(new Color(255,255,255));
            txtLieu.setForeground(new Color(255,255,255));
            
            txtDesign.setText(donnee.getDesign());
            txtLieu.setText(donnee.getLieu());
;
        }
    }
    
    public boolean verifier(){

        if(txtDesign.getText().trim().equals("Designation")){
            lbnom.setForeground(new Color(111,118,127));
            jSeparator1.setForeground(Color.red);
            txtDesign.setText("");
            return false;
        }else if(txtLieu.getText().trim().equals("Lieu")){
            lbprenom.setForeground(new Color(111,118,127));
            jSeparator2.setForeground(Color.red);
            txtLieu.setText("");
            return false;
        }
        return true;
    }

    public Organisme getDonnee(){
        String Design = txtDesign.getText().trim();
        String Lieu = txtLieu.getText().trim();
        return new Organisme(Design,Lieu);
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        GrandPanel = new com.k33ptoo.components.KGradientPanel();
        txtLieu = new javax.swing.JTextField();
        lbprenom = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jSeparator1 = new javax.swing.JSeparator();
        txtDesign = new javax.swing.JTextField();
        lbnom = new javax.swing.JLabel();

        setBackground(new java.awt.Color(42, 53, 63));

        GrandPanel.setBackground(new java.awt.Color(42, 53, 63));
        GrandPanel.setkBorderRadius(20);
        GrandPanel.setkEndColor(new java.awt.Color(42, 53, 63));
        GrandPanel.setkStartColor(new java.awt.Color(42, 53, 63));

        txtLieu.setBackground(new java.awt.Color(42, 53, 63));
        txtLieu.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtLieu.setForeground(new java.awt.Color(154, 159, 165));
        txtLieu.setText("Lieu");
        txtLieu.setBorder(null);
        txtLieu.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtLieuFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtLieuFocusLost(evt);
            }
        });

        lbprenom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbprenom.setForeground(new java.awt.Color(42, 53, 63));
        lbprenom.setText("Lieu");

        jSeparator2.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator2.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator2.setPreferredSize(new java.awt.Dimension(50, 15));

        jSeparator1.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator1.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator1.setPreferredSize(new java.awt.Dimension(50, 15));

        txtDesign.setBackground(new java.awt.Color(42, 53, 63));
        txtDesign.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtDesign.setForeground(new java.awt.Color(154, 159, 165));
        txtDesign.setText("Designation");
        txtDesign.setBorder(null);
        txtDesign.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtDesignFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtDesignFocusLost(evt);
            }
        });

        lbnom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbnom.setForeground(new java.awt.Color(42, 53, 63));
        lbnom.setText("Designation");

        javax.swing.GroupLayout GrandPanelLayout = new javax.swing.GroupLayout(GrandPanel);
        GrandPanel.setLayout(GrandPanelLayout);
        GrandPanelLayout.setHorizontalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbprenom, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbnom, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jSeparator2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtLieu)
                    .addComponent(txtDesign, javax.swing.GroupLayout.DEFAULT_SIZE, 345, Short.MAX_VALUE))
                .addContainerGap(59, Short.MAX_VALUE))
        );
        GrandPanelLayout.setVerticalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lbnom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDesign, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lbprenom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtLieu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(41, Short.MAX_VALUE))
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

    private void txtLieuFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtLieuFocusGained
        jSeparator2.setForeground(new Color(0, 122, 255));
        txtLieu.setCaretColor(new Color(111,118,127));
        if(!txtLieu.getText().equals("Lieu")){
            String val = txtLieu.getText();
            txtLieu.setText(val);
            txtLieu.setForeground(new Color(255,255,255));
            lbprenom.setForeground(new Color(111,118,127));

        }else{
            txtLieu.setForeground(new Color(255,255,255));
            lbprenom.setForeground(new Color(111,118,127));

            txtLieu.setText("");
        }
    }//GEN-LAST:event_txtLieuFocusGained

    private void txtLieuFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtLieuFocusLost
        jSeparator2.setForeground(new Color(200,200,200));
        if (String.valueOf(txtLieu.getText()).isEmpty()){
            txtLieu.setForeground(new Color(154, 159, 165));
            lbprenom.setForeground(new Color(42, 53, 63));
            txtLieu.setText("Lieu");
            jSeparator2.setForeground(new Color(111,118,127));
        }else{
            //if (txtLieu.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
              //  txtLieu.setForeground(new Color(255, 0, 0));
              //  jSeparator2.setForeground(new Color(255, 0, 0));
           // }
           // else{
                jSeparator2.setForeground(new Color(200,200,200));
            //}
        }
    }//GEN-LAST:event_txtLieuFocusLost

    private void txtDesignFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDesignFocusGained
        jSeparator1.setForeground(new Color(0, 122, 255));
        txtDesign.setCaretColor(new Color(111,118,127));
        if(!txtDesign.getText().equals("Designation")){
            String val = txtDesign.getText();
            txtDesign.setText(val);
            txtDesign.setForeground(new Color(255,255,255));
            lbnom.setForeground(new Color(111,118,127));

        }else{
            txtDesign.setForeground(new Color(255,255,255));
            lbnom.setForeground(new Color(111,118,127));

            txtDesign.setText("");
        }
    }//GEN-LAST:event_txtDesignFocusGained

    private void txtDesignFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtDesignFocusLost
        jSeparator1.setForeground(new Color(200,200,200));
        if (String.valueOf(txtDesign.getText()).isEmpty()){
            txtDesign.setForeground(new Color(154, 159, 165));
            lbnom.setForeground(new Color(42, 53, 63));
            txtDesign.setText("Designation");
            jSeparator1.setForeground(new Color(111,118,127));
        }else{
            //if (txtDesign.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
            //    txtDesign.setForeground(new Color(255, 0, 0));
            //    jSeparator1.setForeground(new Color(255, 0, 0));
            //}
           // else{
                jSeparator1.setForeground(new Color(200,200,200));
           // }
        }
    }//GEN-LAST:event_txtDesignFocusLost

    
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
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JLabel lbnom;
    private javax.swing.JLabel lbprenom;
    private javax.swing.JTextField txtDesign;
    private javax.swing.JTextField txtLieu;
    // End of variables declaration//GEN-END:variables
}
