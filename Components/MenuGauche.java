
package Components;
import java.awt.Color;

public class MenuGauche extends javax.swing.JPanel {

    public MenuGauche() {
        initComponents();
        setOpaque(false);
        barreEntre();
        barreSorti();
        btnAccueil.addActionListener(e -> {
            scroll.setBounds(scroll.getX(),btnAccueil.getY(),scroll.getWidth(),btnAccueil.getHeight());
            btnAccueil.setForeground(new Color(255,255,255));
        });
        btnEtudiant.addActionListener(e -> {
            scroll.setBounds(scroll.getX(),btnEtudiant.getY(),scroll.getWidth(),btnEtudiant.getHeight());
            btnEtudiant.setForeground(new Color(255,255,255));
        });
        btnProf.addActionListener(e -> {
            scroll.setBounds(scroll.getX(),btnProf.getY(),scroll.getWidth(),btnProf.getHeight());
            btnProf.setForeground(new Color(255,255,255));
        });
        btnOrg.addActionListener(e -> {
            scroll.setBounds(scroll.getX(),btnOrg.getY(),scroll.getWidth(),btnOrg.getHeight());
            btnOrg.setForeground(new Color(255,255,255));
        });
        btnSout.addActionListener(e -> {
            scroll.setBounds(scroll.getX(),btnSout.getY(),scroll.getWidth(),btnSout.getHeight());
            btnSout.setForeground(new Color(255,255,255));
        });
    }
    
    public final void barreEntre(){
         panelAcc.setBackground(new Color(0,172,0));
    }
    public final void barreSorti(){
        panelAcc.setBackground(new Color(35, 44, 52));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnAccueil = new com.k33ptoo.components.KButton();
        btnEtudiant = new com.k33ptoo.components.KButton();
        btnProf = new com.k33ptoo.components.KButton();
        btnOrg = new com.k33ptoo.components.KButton();
        btnSout = new com.k33ptoo.components.KButton();
        panelAcc = new javax.swing.JPanel();
        panelEtud = new javax.swing.JPanel();
        panelProf = new javax.swing.JPanel();
        panelOrg = new javax.swing.JPanel();
        panelSout = new javax.swing.JPanel();
        scroll = new javax.swing.JPanel();

        setBackground(new java.awt.Color(49, 62, 74));
        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                formMouseEntered(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(35, 44, 52));
        jPanel1.setPreferredSize(new java.awt.Dimension(190, 0));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon("D:\\Projet JAVA\\JavaSwing\\AppGestionSoutenance\\src\\views\\imageIcone\\vert.png")); // NOI18N

        btnAccueil.setBackground(new java.awt.Color(49, 62, 74));
        btnAccueil.setBorder(null);
        btnAccueil.setForeground(new java.awt.Color(154, 159, 165));
        btnAccueil.setToolTipText("");
        btnAccueil.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        btnAccueil.setkBackGroundColor(new java.awt.Color(49, 62, 74));
        btnAccueil.setkBorderRadius(40);
        btnAccueil.setkEndColor(new java.awt.Color(35, 44, 52));
        btnAccueil.setkForeGround(new java.awt.Color(154, 159, 165));
        btnAccueil.setkHoverEndColor(new java.awt.Color(35, 44, 52));
        btnAccueil.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        btnAccueil.setkHoverStartColor(new java.awt.Color(35, 44, 52));
        btnAccueil.setkPressedColor(new java.awt.Color(49, 62, 74));
        btnAccueil.setkSelectedColor(new java.awt.Color(255, 255, 255));
        btnAccueil.setkStartColor(new java.awt.Color(35, 44, 52));
        btnAccueil.setLabel("Accueil");
        btnAccueil.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                btnAccueilFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                btnAccueilFocusLost(evt);
            }
        });
        btnAccueil.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnAccueilMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnAccueilMouseExited(evt);
            }
        });

        btnEtudiant.setBackground(new java.awt.Color(49, 62, 74));
        btnEtudiant.setBorder(null);
        btnEtudiant.setForeground(new java.awt.Color(154, 159, 165));
        btnEtudiant.setText("Etudiant");
        btnEtudiant.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        btnEtudiant.setkBackGroundColor(new java.awt.Color(49, 62, 74));
        btnEtudiant.setkBorderRadius(40);
        btnEtudiant.setkEndColor(new java.awt.Color(35, 44, 52));
        btnEtudiant.setkForeGround(new java.awt.Color(154, 159, 165));
        btnEtudiant.setkHoverEndColor(new java.awt.Color(35, 44, 52));
        btnEtudiant.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        btnEtudiant.setkHoverStartColor(new java.awt.Color(35, 44, 52));
        btnEtudiant.setkPressedColor(new java.awt.Color(49, 62, 74));
        btnEtudiant.setkSelectedColor(new java.awt.Color(255, 255, 255));
        btnEtudiant.setkStartColor(new java.awt.Color(35, 44, 52));
        btnEtudiant.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                btnEtudiantFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                btnEtudiantFocusLost(evt);
            }
        });
        btnEtudiant.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnEtudiantMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnEtudiantMouseExited(evt);
            }
        });
        btnEtudiant.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEtudiantActionPerformed(evt);
            }
        });

        btnProf.setBackground(new java.awt.Color(49, 62, 74));
        btnProf.setBorder(null);
        btnProf.setForeground(new java.awt.Color(154, 159, 165));
        btnProf.setText("Professeur");
        btnProf.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        btnProf.setkBackGroundColor(new java.awt.Color(49, 62, 74));
        btnProf.setkBorderRadius(40);
        btnProf.setkEndColor(new java.awt.Color(35, 44, 52));
        btnProf.setkForeGround(new java.awt.Color(154, 159, 165));
        btnProf.setkHoverEndColor(new java.awt.Color(35, 44, 52));
        btnProf.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        btnProf.setkHoverStartColor(new java.awt.Color(35, 44, 52));
        btnProf.setkPressedColor(new java.awt.Color(49, 62, 74));
        btnProf.setkSelectedColor(new java.awt.Color(255, 255, 255));
        btnProf.setkStartColor(new java.awt.Color(35, 44, 52));
        btnProf.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                btnProfFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                btnProfFocusLost(evt);
            }
        });
        btnProf.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnProfMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnProfMouseExited(evt);
            }
        });

        btnOrg.setBackground(new java.awt.Color(49, 62, 74));
        btnOrg.setBorder(null);
        btnOrg.setForeground(new java.awt.Color(154, 159, 165));
        btnOrg.setText("Organisme");
        btnOrg.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        btnOrg.setkBackGroundColor(new java.awt.Color(49, 62, 74));
        btnOrg.setkBorderRadius(40);
        btnOrg.setkEndColor(new java.awt.Color(35, 44, 52));
        btnOrg.setkForeGround(new java.awt.Color(154, 159, 165));
        btnOrg.setkHoverEndColor(new java.awt.Color(35, 44, 52));
        btnOrg.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        btnOrg.setkHoverStartColor(new java.awt.Color(35, 44, 52));
        btnOrg.setkPressedColor(new java.awt.Color(49, 62, 74));
        btnOrg.setkSelectedColor(new java.awt.Color(255, 255, 255));
        btnOrg.setkStartColor(new java.awt.Color(35, 44, 52));
        btnOrg.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                btnOrgFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                btnOrgFocusLost(evt);
            }
        });
        btnOrg.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnOrgMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnOrgMouseExited(evt);
            }
        });
        btnOrg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnOrgActionPerformed(evt);
            }
        });

        btnSout.setBackground(new java.awt.Color(49, 62, 74));
        btnSout.setBorder(null);
        btnSout.setForeground(new java.awt.Color(154, 159, 165));
        btnSout.setText("Soutenir");
        btnSout.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        btnSout.setkBackGroundColor(new java.awt.Color(49, 62, 74));
        btnSout.setkBorderRadius(40);
        btnSout.setkEndColor(new java.awt.Color(35, 44, 52));
        btnSout.setkForeGround(new java.awt.Color(154, 159, 165));
        btnSout.setkHoverEndColor(new java.awt.Color(35, 44, 52));
        btnSout.setkHoverForeGround(new java.awt.Color(255, 255, 255));
        btnSout.setkHoverStartColor(new java.awt.Color(35, 44, 52));
        btnSout.setkPressedColor(new java.awt.Color(49, 62, 74));
        btnSout.setkSelectedColor(new java.awt.Color(255, 255, 255));
        btnSout.setkStartColor(new java.awt.Color(35, 44, 52));
        btnSout.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                btnSoutFocusGained(evt);
                petitbar(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                btnSoutFocusLost(evt);
            }
        });
        btnSout.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnSoutMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnSoutMouseExited(evt);
            }
        });

        panelAcc.setBackground(new java.awt.Color(35, 44, 52));
        panelAcc.setPreferredSize(new java.awt.Dimension(5, 45));

        javax.swing.GroupLayout panelAccLayout = new javax.swing.GroupLayout(panelAcc);
        panelAcc.setLayout(panelAccLayout);
        panelAccLayout.setHorizontalGroup(
            panelAccLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 5, Short.MAX_VALUE)
        );
        panelAccLayout.setVerticalGroup(
            panelAccLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 34, Short.MAX_VALUE)
        );

        panelEtud.setBackground(new java.awt.Color(35, 44, 52));
        panelEtud.setPreferredSize(new java.awt.Dimension(5, 45));

        javax.swing.GroupLayout panelEtudLayout = new javax.swing.GroupLayout(panelEtud);
        panelEtud.setLayout(panelEtudLayout);
        panelEtudLayout.setHorizontalGroup(
            panelEtudLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelEtudLayout.setVerticalGroup(
            panelEtudLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelProf.setBackground(new java.awt.Color(35, 44, 52));
        panelProf.setPreferredSize(new java.awt.Dimension(5, 45));

        javax.swing.GroupLayout panelProfLayout = new javax.swing.GroupLayout(panelProf);
        panelProf.setLayout(panelProfLayout);
        panelProfLayout.setHorizontalGroup(
            panelProfLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelProfLayout.setVerticalGroup(
            panelProfLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelOrg.setBackground(new java.awt.Color(35, 44, 52));
        panelOrg.setPreferredSize(new java.awt.Dimension(5, 45));

        javax.swing.GroupLayout panelOrgLayout = new javax.swing.GroupLayout(panelOrg);
        panelOrg.setLayout(panelOrgLayout);
        panelOrgLayout.setHorizontalGroup(
            panelOrgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelOrgLayout.setVerticalGroup(
            panelOrgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        panelSout.setBackground(new java.awt.Color(35, 44, 52));
        panelSout.setPreferredSize(new java.awt.Dimension(5, 45));

        javax.swing.GroupLayout panelSoutLayout = new javax.swing.GroupLayout(panelSout);
        panelSout.setLayout(panelSoutLayout);
        panelSoutLayout.setHorizontalGroup(
            panelSoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelSoutLayout.setVerticalGroup(
            panelSoutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout scrollLayout = new javax.swing.GroupLayout(scroll);
        scroll.setLayout(scrollLayout);
        scrollLayout.setHorizontalGroup(
            scrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 10, Short.MAX_VALUE)
        );
        scrollLayout.setVerticalGroup(
            scrollLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 36, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelAcc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelEtud, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelProf, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelOrg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelSout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnSout, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(btnOrg, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(btnProf, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(btnEtudiant, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(btnAccueil, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelAcc, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(btnAccueil, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelEtud, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(btnEtudiant, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelProf, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(btnProf, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelOrg, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(btnOrg, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(panelSout, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE)
                            .addComponent(btnSout, javax.swing.GroupLayout.DEFAULT_SIZE, 34, Short.MAX_VALUE))
                        .addGap(189, 189, 189))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(scroll, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 548, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnEtudiantActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEtudiantActionPerformed

    }//GEN-LAST:event_btnEtudiantActionPerformed

    private void btnAccueilFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnAccueilFocusGained
        panelAcc.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnAccueilFocusGained

    private void btnAccueilFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnAccueilFocusLost
        panelAcc.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnAccueilFocusLost

    private void btnEtudiantFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnEtudiantFocusGained
        panelEtud.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnEtudiantFocusGained

    private void btnEtudiantFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnEtudiantFocusLost
        panelEtud.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnEtudiantFocusLost

    private void btnProfFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnProfFocusGained
         panelProf.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnProfFocusGained

    private void btnProfFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnProfFocusLost
        panelProf.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnProfFocusLost

    private void btnOrgFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnOrgFocusGained
         panelOrg.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnOrgFocusGained

    private void btnOrgFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnOrgFocusLost
        panelOrg.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnOrgFocusLost

    private void btnSoutFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnSoutFocusGained
         panelSout.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnSoutFocusGained

    private void petitbar(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_petitbar
        // TODO add your handling code here:
    }//GEN-LAST:event_petitbar

    private void btnSoutFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_btnSoutFocusLost
        panelSout.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnSoutFocusLost

    private void formMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_formMouseEntered

    private void btnAccueilMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAccueilMouseEntered
        panelAcc.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnAccueilMouseEntered

    private void btnAccueilMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAccueilMouseExited
        panelAcc.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnAccueilMouseExited

    private void btnEtudiantMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEtudiantMouseEntered
         panelEtud.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnEtudiantMouseEntered

    private void btnEtudiantMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEtudiantMouseExited
        panelEtud.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnEtudiantMouseExited

    private void btnProfMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProfMouseEntered
         panelProf.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnProfMouseEntered

    private void btnProfMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnProfMouseExited
        panelProf.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnProfMouseExited

    private void btnOrgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnOrgActionPerformed

    }//GEN-LAST:event_btnOrgActionPerformed

    private void btnOrgMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnOrgMouseEntered
        panelOrg.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnOrgMouseEntered

    private void btnOrgMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnOrgMouseExited
        panelOrg.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnOrgMouseExited

    private void btnSoutMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSoutMouseEntered
        panelSout.setBackground(new Color(0,172,0));
    }//GEN-LAST:event_btnSoutMouseEntered

    private void btnSoutMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnSoutMouseExited
        panelSout.setBackground(new Color(35, 44, 52));
    }//GEN-LAST:event_btnSoutMouseExited


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.k33ptoo.components.KButton btnAccueil;
    private com.k33ptoo.components.KButton btnEtudiant;
    private com.k33ptoo.components.KButton btnOrg;
    private com.k33ptoo.components.KButton btnProf;
    private com.k33ptoo.components.KButton btnSout;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel panelAcc;
    private javax.swing.JPanel panelEtud;
    private javax.swing.JPanel panelOrg;
    private javax.swing.JPanel panelProf;
    private javax.swing.JPanel panelSout;
    private javax.swing.JPanel scroll;
    // End of variables declaration//GEN-END:variables
}
