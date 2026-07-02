
package AppMain;
//Vrai main
import com.formdev.flatlaf.FlatLightLaf;
import java.awt.Color;
import java.awt.Point;
import javax.swing.SwingUtilities;
import java.time.LocalDate;
import Components.Event.MenuEvent;
import com.formdev.flatlaf.FlatLaf;
import com.formdev.flatlaf.fonts.roboto.FlatRobotoFont;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import java.awt.Component;
import java.awt.Font;
import javax.swing.UIManager;
import model.DB_CRUD.DBConnexion;
import views.Accueil.FormAccueil;
import views.Etudiant.FormEtudiant;
import views.Organisme.FormOrganisme;
import views.Professeur.FormProfesseur;
import views.Soutenance.FormSoutenance;

public class AppMain extends javax.swing.JFrame {
    private final LocalDate today = LocalDate.now();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AppMain.class.getName());
    private Point poinInitial;
 
    public AppMain() {
        initComponents();
        UIManager.put("TitleLabel.foreground", new Color(255,255,255));
        UIManager.put("TitleLabel.font", new Font("Franklin Gothic Book",Font.BOLD,14));
        getContentPane().setBackground(new Color(0, 122, 255));
        this.setLocationRelativeTo(null);
        SwingUtilities.invokeLater(() ->{
           this.getContentPane().requestFocusInWindow(); 
        });
        MenuEvent event= new MenuEvent(){
            @Override
            public void menuSelected(int index){
                switch (index) {
                    case 0 -> showForm(new FormAccueil());
                    case 1 -> showForm(new FormSoutenance());
                    case 2 -> showForm(new FormEtudiant());
                    case 3 -> showForm(new FormProfesseur());
                    case 4 -> showForm(new FormOrganisme());
                }
            }
        };
        menu.initMenu(event);
        menu.setSelected(0);
        
                
    }

    
    private void showForm(Component com) {
      body.removeAll();
      body.add(com);
      body.revalidate();
      body.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        menu = new Components.Menu();
        body = new views.SwingComponent.RoundPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(35, 44, 52));
        jPanel1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                jPanel1MouseDragged(evt);
            }
        });
        jPanel1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jPanel1MousePressed(evt);
            }
        });

        body.setBackground(new java.awt.Color(42, 53, 63));
        body.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(menu, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(body, javax.swing.GroupLayout.DEFAULT_SIZE, 864, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(menu, javax.swing.GroupLayout.DEFAULT_SIZE, 578, Short.MAX_VALUE)
            .addComponent(body, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(2, 2, 2)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jPanel1MouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MouseDragged

       Point p = evt.getLocationOnScreen();
       setLocation(p.x - poinInitial.x,p.y - poinInitial.y);
    }//GEN-LAST:event_jPanel1MouseDragged

    private void jPanel1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel1MousePressed
        poinInitial = evt.getPoint();
    }//GEN-LAST:event_jPanel1MousePressed

    public boolean estConnecter(){
        return DBConnexion.testConnection();
    }
    public static void main(String args[]) { 
        FlatRobotoFont.install();
        FlatLaf.registerCustomDefaultsSource("sample.themes");
        UIManager.put("defaultFont", new Font(FlatRobotoFont.FAMILY, Font.PLAIN, 13));
        FlatMacDarkLaf.setup();
        try{
            if (DBConnexion.testConnection()){
                java.awt.EventQueue.invokeLater(() 
                -> new AppMain().setVisible(true)
                ); 
            }else{
               System.out.println("velomy ny WampServer an'lah bain"); 
            }
        }catch(NullPointerException ex){
            
        }
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private views.SwingComponent.RoundPanel body;
    private javax.swing.JPanel jPanel1;
    private Components.Menu menu;
    // End of variables declaration//GEN-END:variables
}
