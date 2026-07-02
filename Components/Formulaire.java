package Components;

import java.awt.Color;

public class Formulaire extends javax.swing.JPanel {

    public Formulaire() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        labNom = new javax.swing.JLabel();
        NomUser = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        SeconnectBtn = new com.k33ptoo.components.KButton();
        Prenom = new javax.swing.JTextField();
        labNom1 = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        labNom2 = new javax.swing.JLabel();
        NomUser2 = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        NomUser3 = new javax.swing.JTextField();
        labNom3 = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        SeconnectBtn1 = new com.k33ptoo.components.KButton();

        setBackground(new java.awt.Color(49, 62, 74));

        kGradientPanel1.setBackground(new java.awt.Color(49, 62, 74));
        kGradientPanel1.setkBorderRadius(20);
        kGradientPanel1.setkEndColor(new java.awt.Color(35, 44, 52));
        kGradientPanel1.setkStartColor(new java.awt.Color(35, 44, 52));

        labNom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labNom.setForeground(new java.awt.Color(35, 44, 52));
        labNom.setText("Nom");

        NomUser.setBackground(new java.awt.Color(35, 44, 52));
        NomUser.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        NomUser.setForeground(new java.awt.Color(154, 159, 165));
        NomUser.setText("Nom");
        NomUser.setBorder(null);
        NomUser.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                NomUserFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                NomUserFocusLost(evt);
            }
        });

        jSeparator1.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator1.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator1.setPreferredSize(new java.awt.Dimension(50, 15));

        SeconnectBtn.setBorder(null);
        SeconnectBtn.setText("Se connecter");
        SeconnectBtn.setFocusPainted(false);
        SeconnectBtn.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        SeconnectBtn.setkBorderRadius(20);
        SeconnectBtn.setkFillButton(false);
        SeconnectBtn.setkPressedColor(new java.awt.Color(35, 44, 52));

        Prenom.setBackground(new java.awt.Color(35, 44, 52));
        Prenom.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        Prenom.setForeground(new java.awt.Color(154, 159, 165));
        Prenom.setText("Nom");
        Prenom.setBorder(null);
        Prenom.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                PrenomFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                PrenomFocusLost(evt);
            }
        });
        Prenom.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                PrenomActionPerformed(evt);
            }
        });

        labNom1.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labNom1.setForeground(new java.awt.Color(35, 44, 52));
        labNom1.setText("Nom");

        jSeparator2.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator2.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator2.setPreferredSize(new java.awt.Dimension(50, 15));

        labNom2.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labNom2.setForeground(new java.awt.Color(35, 44, 52));
        labNom2.setText("Nom");

        NomUser2.setBackground(new java.awt.Color(35, 44, 52));
        NomUser2.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        NomUser2.setForeground(new java.awt.Color(154, 159, 165));
        NomUser2.setText("Nom");
        NomUser2.setBorder(null);
        NomUser2.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                NomUser2FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                NomUser2FocusLost(evt);
            }
        });

        jSeparator3.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator3.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator3.setPreferredSize(new java.awt.Dimension(50, 15));

        NomUser3.setBackground(new java.awt.Color(35, 44, 52));
        NomUser3.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        NomUser3.setForeground(new java.awt.Color(154, 159, 165));
        NomUser3.setText("Nom");
        NomUser3.setBorder(null);
        NomUser3.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                NomUser3FocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                NomUser3FocusLost(evt);
            }
        });

        labNom3.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labNom3.setForeground(new java.awt.Color(35, 44, 52));
        labNom3.setText("Nom");

        jSeparator4.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator4.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator4.setPreferredSize(new java.awt.Dimension(50, 15));

        SeconnectBtn1.setBorder(null);
        SeconnectBtn1.setText("Se connecter");
        SeconnectBtn1.setFocusPainted(false);
        SeconnectBtn1.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        SeconnectBtn1.setkBorderRadius(20);
        SeconnectBtn1.setkFillButton(false);
        SeconnectBtn1.setkPressedColor(new java.awt.Color(35, 44, 52));

        javax.swing.GroupLayout kGradientPanel1Layout = new javax.swing.GroupLayout(kGradientPanel1);
        kGradientPanel1.setLayout(kGradientPanel1Layout);
        kGradientPanel1Layout.setHorizontalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(kGradientPanel1Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(SeconnectBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE)
                        .addGap(47, 47, 47)
                        .addComponent(SeconnectBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(labNom, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(NomUser)
                            .addComponent(Prenom)
                            .addComponent(labNom1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(labNom2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(NomUser2)
                            .addComponent(jSeparator3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(NomUser3)
                            .addComponent(labNom3, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 305, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(43, 43, 43))
        );
        kGradientPanel1Layout.setVerticalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(54, 54, 54)
                .addComponent(labNom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NomUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labNom1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Prenom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labNom2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NomUser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labNom3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NomUser3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(SeconnectBtn1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(SeconnectBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kGradientPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kGradientPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void NomUserFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NomUserFocusGained
        jSeparator1.setForeground(new Color(0,255,0));
        NomUser.setCaretColor(new Color(111,118,127));
        if(!NomUser.getText().equals("Nom")){
            String val = NomUser.getText();
            NomUser.setText(val);
            NomUser.setForeground(new Color(255,255,255));
            labNom.setForeground(new Color(111,118,127));

        }else{
            NomUser.setForeground(new Color(255,255,255));
            labNom.setForeground(new Color(111,118,127));

            NomUser.setText("");
        }
    }//GEN-LAST:event_NomUserFocusGained

    private void NomUserFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NomUserFocusLost
        jSeparator1.setForeground(new Color(200,200,200));
        if (String.valueOf(NomUser.getText()).isEmpty()){
            NomUser.setForeground(new Color(154, 159, 165));
            labNom.setForeground(new Color(35,44,52));
            NomUser.setText("Nom");
            jSeparator1.setForeground(new Color(111,118,127));
        }
    }//GEN-LAST:event_NomUserFocusLost

    private void PrenomFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_PrenomFocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_PrenomFocusGained

    private void PrenomFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_PrenomFocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_PrenomFocusLost

    private void NomUser2FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NomUser2FocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_NomUser2FocusGained

    private void NomUser2FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NomUser2FocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_NomUser2FocusLost

    private void NomUser3FocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NomUser3FocusGained
        // TODO add your handling code here:
    }//GEN-LAST:event_NomUser3FocusGained

    private void NomUser3FocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_NomUser3FocusLost
        // TODO add your handling code here:
    }//GEN-LAST:event_NomUser3FocusLost

    private void PrenomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_PrenomActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_PrenomActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NomUser;
    private javax.swing.JTextField NomUser2;
    private javax.swing.JTextField NomUser3;
    private javax.swing.JTextField Prenom;
    private com.k33ptoo.components.KButton SeconnectBtn;
    private com.k33ptoo.components.KButton SeconnectBtn1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private com.k33ptoo.components.KGradientPanel kGradientPanel1;
    private javax.swing.JLabel labNom;
    private javax.swing.JLabel labNom1;
    private javax.swing.JLabel labNom2;
    private javax.swing.JLabel labNom3;
    // End of variables declaration//GEN-END:variables
}
