package views.Soutenance;

import views.Etudiant.*;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.SwingUtilities;
import model.DB_CRUD.OrganismeDB;
import model.DB_CRUD.ProfesseurDB;
import model.DB_CRUD.SoutenirDB;
import model.Etudiant;
import model.Organisme;
import model.Professeur;
import model.Soutenir;

public class FormulaireSoutenance extends javax.swing.JPanel {

    OrganismeDB org = new OrganismeDB();
    Map<String, Integer> organism = new HashMap<>();
    public FormulaireSoutenance() {
        initComponents();
        setFocusable(true);
        datePicker.setCloseAfterSelected(true);
        datePicker.setEditor(txtDate);
        panelNote.setVisible(false);
        setOpaque(true);
    }

    public void init() {
      //  txtMatricule.grabFocus();
    }

    public void loadDonnee(Etudiant donnee ,Soutenir soutien){     
            try {
                OrganismeDB org = new OrganismeDB();
                ProfesseurDB prof = new ProfesseurDB();
                SoutenirDB sout = new SoutenirDB();
                
                List<Professeur> listeprof = prof.afficherProfesseur();
                List<Organisme> listeorg = org.afficherOrganisme();
                for (Organisme or : listeorg) {
                    txtOrganisme.addItem(or.getDesign());   
                    organism.put(or.getDesign(), or.getIdOrg());
                    if (soutien != null && soutien.getIdOrg()== or.getIdOrg()) {
                        txtOrganisme.setSelectedItem(or.getDesign());
                    }
                }
                for (Professeur or : listeprof) {
                    txtExaminateur.addItem(or.getNomProf());
                    txtPresident.addItem(or.getNomProf());
                    txtRappInterne.addItem(or.getNomProf());
                    if (soutien != null && soutien.getExaminateur().equals(or.getNomProf())) {
                        txtExaminateur.setSelectedItem(or.getNomProf());
                    }
                    if (soutien != null && soutien.getPresident().equals(or.getNomProf())) {
                        txtPresident.setSelectedItem(or.getNomProf());
                    }
                    if (soutien != null && soutien.getRapportInt().equals(or.getNomProf())) {
                        txtRappInterne.setSelectedItem(or.getNomProf());
                    }
                }
                if (soutien != null ){
                    txtRappExterne.setText(soutien.getRapportExt());
                     if (soutien.getDateSout()!= null) {
                         datePicker.setSelectedDate(soutien.getDateSout());
                     }    
                     String note = sout.NoteEtudiant(soutien.getMatricule(), soutien.getAnneeUniv()).toString();
                       txtNote.setText(note);  
                       lbnote.setForeground(new Color(111,118,127));
                 }
            } catch (Exception e) {
                e.printStackTrace();
            }
        if (donnee != null){
            lbmatricule.setForeground(new Color(111,118,127));
            lbnom.setForeground(new Color(111,118,127));
            
            jSeparator1.setForeground(new Color(200,200,200));
            jSeparator2.setForeground(new Color(200,200,200));
            jSeparator40.setForeground(new Color(200,200,200));
            
            txtMatricule.setForeground(new Color(255,255,255));
            txtNom.setForeground(new Color(255,255,255));
             
            txtMatricule.setText(donnee.getMatricule());
            txtNom.setText(donnee.getNom()+ "  " + donnee.getPrenom());
            
            
 
        }
    }
    public void ConvertiTrue(){
        panelNote.setVisible(true);
    }
    public boolean verifier(){
         if(txtOrganisme.getSelectedItem().equals("<Selectionner un Organisme>")){
            return false;
        }else if(txtExaminateur.getSelectedItem().equals("<Selectionner un Professeur>") || txtPresident.getSelectedItem().equals("<Selectionner un Professeur>") ||txtRappInterne.getSelectedItem().equals("<Selectionner un Professeur>")){
            return false;
        }else if (!txtAnneUniv.getText().matches("\\d{4}-\\d{4}")){
            return false;
        }
        return true;
    }

    public Soutenir getDonnee(){
        Integer note = null;
        String matricule = txtMatricule.getText().trim();
        int idOrg = organism.get(txtOrganisme.getSelectedItem().toString());
        String RapportExt = (txtRappExterne.getText().equals("Rapporteur Externe"))? "Aucune" :  txtRappExterne.getText().trim();
        String president = txtPresident.getSelectedItem().toString();
        String examinateur = txtExaminateur.getSelectedItem().toString();
        String rapportInt = txtRappInterne.getSelectedItem().toString();
        String anneUniv = txtAnneUniv.getText().trim();
        LocalDate dateSout = datePicker.isDateSelected() ? Date.valueOf(datePicker.getSelectedDate()).toLocalDate() : LocalDate.now();
             
             String textNote = txtNote.getText().trim();
             if (textNote.isEmpty() || textNote.equals("Note")){
                 note = null;
             }else{
                 note = Integer.parseInt(textNote); 
             }
            if (note == null){
                return new Soutenir(idOrg,matricule, anneUniv, president, examinateur, rapportInt,RapportExt,dateSout);
            }else{
                
            
            return new Soutenir(note,idOrg,matricule, anneUniv, president, examinateur, rapportInt,RapportExt,dateSout);
            }
  
        
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        datePicker = new raven.datetime.component.date.DatePicker();
        GrandPanel = new com.k33ptoo.components.KGradientPanel();
        lbmatricule = new javax.swing.JLabel();
        txtMatricule = new javax.swing.JTextField();
        jSeparator40 = new javax.swing.JSeparator();
        txtRappExterne = new javax.swing.JTextField();
        lbprenom = new javax.swing.JLabel();
        jSeparator2 = new javax.swing.JSeparator();
        jLabel2 = new javax.swing.JLabel();
        txtOrganisme = new javax.swing.JComboBox<>();
        jSeparator1 = new javax.swing.JSeparator();
        txtNom = new javax.swing.JTextField();
        lbnom = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtExaminateur = new javax.swing.JComboBox<>();
        txtPresident = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtRappInterne = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtAnneUniv = new javax.swing.JTextField();
        jSeparator3 = new javax.swing.JSeparator();
        lbAnnee = new javax.swing.JLabel();
        jSeparator4 = new javax.swing.JSeparator();
        lbDate = new javax.swing.JLabel();
        jSeparator5 = new javax.swing.JSeparator();
        txtDate = new javax.swing.JFormattedTextField();
        panelNote = new com.k33ptoo.components.KGradientPanel();
        jSeparator6 = new javax.swing.JSeparator();
        txtNote = new javax.swing.JTextField();
        lbnote = new javax.swing.JLabel();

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

        txtRappExterne.setBackground(new java.awt.Color(42, 53, 63));
        txtRappExterne.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtRappExterne.setForeground(new java.awt.Color(154, 159, 165));
        txtRappExterne.setText("Rapporteur Externe");
        txtRappExterne.setBorder(null);
        txtRappExterne.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtRappExterneFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtRappExterneFocusLost(evt);
            }
        });

        lbprenom.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbprenom.setForeground(new java.awt.Color(42, 53, 63));
        lbprenom.setText("Rapporteur Extene");

        jSeparator2.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator2.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator2.setPreferredSize(new java.awt.Dimension(50, 15));

        jLabel2.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Organisme :");

        txtOrganisme.setBackground(new java.awt.Color(42, 53, 63));
        txtOrganisme.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtOrganisme.setForeground(new java.awt.Color(255, 255, 255));
        txtOrganisme.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<Selectionner un Organisme>" }));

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

        jLabel3.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Examinateur :");

        txtExaminateur.setBackground(new java.awt.Color(42, 53, 63));
        txtExaminateur.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtExaminateur.setForeground(new java.awt.Color(255, 255, 255));
        txtExaminateur.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<Selectionner un Professeur>" }));

        txtPresident.setBackground(new java.awt.Color(42, 53, 63));
        txtPresident.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtPresident.setForeground(new java.awt.Color(255, 255, 255));
        txtPresident.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<Selectionner un Professeur>" }));

        jLabel4.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("President :");

        txtRappInterne.setBackground(new java.awt.Color(42, 53, 63));
        txtRappInterne.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        txtRappInterne.setForeground(new java.awt.Color(255, 255, 255));
        txtRappInterne.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "<Selectionner un Professeur>" }));

        jLabel5.setFont(new java.awt.Font("Century Gothic", 1, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Rapporteur interne:");

        txtAnneUniv.setBackground(new java.awt.Color(42, 53, 63));
        txtAnneUniv.setFont(new java.awt.Font("Century Gothic", 0, 14)); // NOI18N
        txtAnneUniv.setForeground(new java.awt.Color(255, 255, 255));
        txtAnneUniv.setText("2024-2025");
        txtAnneUniv.setBorder(null);
        txtAnneUniv.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtAnneUnivFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtAnneUnivFocusLost(evt);
            }
        });

        jSeparator3.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator3.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator3.setPreferredSize(new java.awt.Dimension(50, 15));

        lbAnnee.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbAnnee.setForeground(new java.awt.Color(154, 159, 165));
        lbAnnee.setText("Année Universitaire");

        jSeparator4.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator4.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator4.setPreferredSize(new java.awt.Dimension(50, 15));

        lbDate.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N
        lbDate.setForeground(new java.awt.Color(154, 159, 165));
        lbDate.setText("Date Soutenance");

        jSeparator5.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator5.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator5.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator5.setPreferredSize(new java.awt.Dimension(50, 15));

        txtDate.setBackground(new java.awt.Color(42, 53, 63));
        txtDate.setBorder(null);
        txtDate.setForeground(new java.awt.Color(255, 255, 255));
        txtDate.setText("Date Soutenance");
        txtDate.setFont(new java.awt.Font("Century Gothic", 0, 12)); // NOI18N

        panelNote.setBackground(new java.awt.Color(42, 53, 63));
        panelNote.setToolTipText("");
        panelNote.setkBorderRadius(30);
        panelNote.setkEndColor(new java.awt.Color(0, 122, 255));
        panelNote.setkFillBackground(false);
        panelNote.setkStartColor(new java.awt.Color(0, 122, 255));

        jSeparator6.setBackground(new java.awt.Color(111, 118, 127));
        jSeparator6.setForeground(new java.awt.Color(200, 200, 200));
        jSeparator6.setPreferredSize(new java.awt.Dimension(50, 15));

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

        javax.swing.GroupLayout panelNoteLayout = new javax.swing.GroupLayout(panelNote);
        panelNote.setLayout(panelNoteLayout);
        panelNoteLayout.setHorizontalGroup(
            panelNoteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelNoteLayout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(panelNoteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jSeparator6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNote, javax.swing.GroupLayout.DEFAULT_SIZE, 109, Short.MAX_VALUE)
                    .addComponent(lbnote, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        panelNoteLayout.setVerticalGroup(
            panelNoteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelNoteLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lbnote)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout GrandPanelLayout = new javax.swing.GroupLayout(GrandPanel);
        GrandPanel.setLayout(GrandPanelLayout);
        GrandPanelLayout.setHorizontalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrandPanelLayout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, GrandPanelLayout.createSequentialGroup()
                        .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jSeparator2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, GrandPanelLayout.createSequentialGroup()
                                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtMatricule)
                                        .addComponent(jSeparator40, javax.swing.GroupLayout.DEFAULT_SIZE, 107, Short.MAX_VALUE)
                                        .addComponent(lbmatricule, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(22, 22, 22)
                                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtOrganisme, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, GrandPanelLayout.createSequentialGroup()
                                        .addComponent(lbnom, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addGroup(GrandPanelLayout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(txtPresident, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(txtExaminateur, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtNom)))
                            .addComponent(txtRappExterne, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, GrandPanelLayout.createSequentialGroup()
                                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jLabel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtRappInterne, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(GrandPanelLayout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(panelNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbDate, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(lbAnnee, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(txtAnneUniv, javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jSeparator3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jSeparator4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtDate, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)))))
                        .addContainerGap())
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addComponent(lbprenom, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        GrandPanelLayout.setVerticalGroup(
            GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, GrandPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, GrandPanelLayout.createSequentialGroup()
                        .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbmatricule)
                            .addComponent(lbnom))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtMatricule, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNom, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator40, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtOrganisme, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtExaminateur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPresident, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtRappInterne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbprenom)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtRappExterne, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(GrandPanelLayout.createSequentialGroup()
                        .addComponent(lbAnnee)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtAnneUniv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbDate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, 19, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSeparator4, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(GrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(panelNote, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jSeparator5, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(GrandPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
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

    private void txtRappExterneFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtRappExterneFocusGained
        jSeparator2.setForeground(new Color(0, 122, 255));
        txtRappExterne.setCaretColor(new Color(111,118,127));
        if(!txtRappExterne.getText().equals("Rapporteur Externe")){
            String val = txtRappExterne.getText();
            txtRappExterne.setText(val);
            txtRappExterne.setForeground(new Color(255,255,255));
            lbprenom.setForeground(new Color(111,118,127));

        }else{
            txtRappExterne.setForeground(new Color(255,255,255));
            lbprenom.setForeground(new Color(111,118,127));

            txtRappExterne.setText("");
        }
    }//GEN-LAST:event_txtRappExterneFocusGained

    private void txtRappExterneFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtRappExterneFocusLost
        jSeparator2.setForeground(new Color(200,200,200));
        if (String.valueOf(txtRappExterne.getText()).isEmpty()){
            txtRappExterne.setForeground(new Color(154, 159, 165));
            lbprenom.setForeground(new Color(42, 53, 63));
            txtRappExterne.setText("Rapporteur Externe");
            jSeparator2.setForeground(new Color(111,118,127));
        }else{
            if (txtRappExterne.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
                txtRappExterne.setForeground(new Color(255, 0, 0));
                jSeparator2.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator2.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtRappExterneFocusLost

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

    private void txtAnneUnivFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtAnneUnivFocusGained
        jSeparator3.setForeground(new Color(0, 122, 255));
        txtAnneUniv.setCaretColor(new Color(111,118,127));
        if(!txtAnneUniv.getText().equals("Année Universitaire")){
            String val = txtAnneUniv.getText();
            txtAnneUniv.setText(val);
            txtAnneUniv.setForeground(new Color(255,255,255));
            lbAnnee.setForeground(new Color(111,118,127));
        }else{
            txtAnneUniv.setForeground(new Color(255,255,255));
            lbAnnee.setForeground(new Color(111,118,127));
            txtAnneUniv.setText("");
        }
    }//GEN-LAST:event_txtAnneUnivFocusGained

    private void txtAnneUnivFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtAnneUnivFocusLost
        jSeparator3.setForeground(new Color(200,200,200));
        if (String.valueOf(txtAnneUniv.getText()).isEmpty()){
            txtAnneUniv.setForeground(new Color(154, 159, 165));
            lbAnnee.setForeground(new Color(42, 53, 63));
            txtAnneUniv.setText("Année Universitaire");
            jSeparator3.setForeground(new Color(111,118,127));
        }else{
            if (!txtAnneUniv.getText().matches("\\d{4}-\\d{4}")){
                txtAnneUniv.setForeground(new Color(255, 0, 0));
                jSeparator3.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator3.setForeground(new Color(200,200,200));
            }
        }
    }//GEN-LAST:event_txtAnneUnivFocusLost

    private void txtNoteFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtNoteFocusGained
        jSeparator6.setForeground(new Color(0, 122, 255));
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
        jSeparator6.setForeground(new Color(200,200,200));
        if (String.valueOf(txtNote.getText()).isEmpty()){
            txtNote.setForeground(new Color(154, 159, 165));
            lbnote.setForeground(new Color(42, 53, 63));
            txtNote.setText("Note");
            jSeparator6.setForeground(new Color(111,118,127));
        }else{
            if (!txtNote.getText().matches(".*(\\d|[^a-zA-Z0-9\\s]).*")){
                txtNote.setForeground(new Color(255, 0, 0));
                jSeparator6.setForeground(new Color(255, 0, 0));
            }
            else{
                jSeparator6.setForeground(new Color(200,200,200));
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
    private raven.datetime.component.date.DatePicker datePicker;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JSeparator jSeparator4;
    private javax.swing.JSeparator jSeparator40;
    private javax.swing.JSeparator jSeparator5;
    private javax.swing.JSeparator jSeparator6;
    private javax.swing.JLabel lbAnnee;
    private javax.swing.JLabel lbDate;
    private javax.swing.JLabel lbmatricule;
    private javax.swing.JLabel lbnom;
    private javax.swing.JLabel lbnote;
    private javax.swing.JLabel lbprenom;
    private com.k33ptoo.components.KGradientPanel panelNote;
    private javax.swing.JTextField txtAnneUniv;
    private javax.swing.JFormattedTextField txtDate;
    private javax.swing.JComboBox<String> txtExaminateur;
    private javax.swing.JTextField txtMatricule;
    private javax.swing.JTextField txtNom;
    private javax.swing.JTextField txtNote;
    private javax.swing.JComboBox<String> txtOrganisme;
    private javax.swing.JComboBox<String> txtPresident;
    private javax.swing.JTextField txtRappExterne;
    private javax.swing.JComboBox<String> txtRappInterne;
    // End of variables declaration//GEN-END:variables
}
