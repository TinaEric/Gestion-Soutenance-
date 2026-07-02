
package Components;

import java.awt.Color;

public class Login extends javax.swing.JPanel {

    public Login() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        kGradientPanel1 = new com.k33ptoo.components.KGradientPanel();
        labNom = new javax.swing.JLabel();
        NomUser = new javax.swing.JTextField();
        jSeparator1 = new javax.swing.JSeparator();
        labPwd = new javax.swing.JLabel();
        passWord = new javax.swing.JPasswordField();
        jSeparator2 = new javax.swing.JSeparator();
        SeconnectBtn = new com.k33ptoo.components.KButton();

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

        labPwd.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        labPwd.setForeground(new java.awt.Color(35, 44, 52));
        labPwd.setText("Mot de passe");

        passWord.setBackground(new java.awt.Color(35, 44, 52));
        passWord.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        passWord.setForeground(new java.awt.Color(154, 159, 165));
        passWord.setText("Mot de passe");
        passWord.setBorder(null);
        passWord.setEchoChar((char) 0);
        passWord.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                passWordFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                passWordFocusLost(evt);
            }
        });

        jSeparator2.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator2.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator2.setPreferredSize(new java.awt.Dimension(50, 15));

        SeconnectBtn.setBorder(null);
        SeconnectBtn.setText("Se connecter");
        SeconnectBtn.setFocusPainted(false);
        SeconnectBtn.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        SeconnectBtn.setkBorderRadius(20);
        SeconnectBtn.setkFillButton(false);
        SeconnectBtn.setkPressedColor(new java.awt.Color(35, 44, 52));

        javax.swing.GroupLayout kGradientPanel1Layout = new javax.swing.GroupLayout(kGradientPanel1);
        kGradientPanel1.setLayout(kGradientPanel1Layout);
        kGradientPanel1Layout.setHorizontalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(labPwd)
                    .addComponent(labNom)
                    .addComponent(SeconnectBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(NomUser)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(passWord)
                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );
        kGradientPanel1Layout.setVerticalGroup(
            kGradientPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(kGradientPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(labNom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(NomUser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labPwd)
                .addGap(5, 5, 5)
                .addComponent(passWord, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(SeconnectBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kGradientPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(kGradientPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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

    private void passWordFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passWordFocusGained
        jSeparator2.setForeground(new Color(0,255,0));
        passWord.setCaretColor(new Color(111,118,127));
        if (!String.valueOf(passWord.getPassword()).equals("Mot de passe")){
            String val = String.valueOf(passWord.getPassword());
            passWord.setForeground(new Color(255,255,255));
            labPwd.setForeground(new Color(111,118,127));

            passWord.setText(val);
            passWord.setEchoChar('\u2022');
        }else{
            passWord.setForeground(new Color(255,255,255));
            labPwd.setForeground(new Color(111,118,127));
            passWord.setText("");

            passWord.setEchoChar('\u2022');
        }
    }//GEN-LAST:event_passWordFocusGained

    private void passWordFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_passWordFocusLost
        jSeparator2.setForeground(new Color(200,200,200));
        if (String.valueOf(passWord.getPassword()).isEmpty()){
            passWord.setForeground(new Color(154, 159, 165));
            labPwd.setForeground(new Color(35,44,52));
            passWord.setText("Mot de passe");
            jSeparator2.setForeground(new Color(111,118,127));
            passWord.setEchoChar((char) 0);
        }
    }//GEN-LAST:event_passWordFocusLost


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField NomUser;
    private com.k33ptoo.components.KButton SeconnectBtn;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private com.k33ptoo.components.KGradientPanel kGradientPanel1;
    private javax.swing.JLabel labNom;
    private javax.swing.JLabel labPwd;
    private javax.swing.JPasswordField passWord;
    // End of variables declaration//GEN-END:variables
}
