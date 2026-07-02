package model.DB_CRUD;

import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.File;
import java.io.IOException;
import java.sql.*;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

public class ProcesVerbal {

    // 🔤 Polices utilisées dans le document PDF
     private static final PDType1Font FONT_TITRE = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
    private static final PDType1Font FONT_SOUS_TITRE = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
    private static final PDType1Font FONT_TEXTE = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
    private static final PDType1Font FONT_SIGNATURE = new PDType1Font(Standard14Fonts.FontName.HELVETICA_OBLIQUE);
 
    // 📐 Dimensions de la page A4 en points typographiques
    private static final float PAGE_WIDTH = 595;
    private static final float PAGE_HEIGHT = 842;
    private static final float MARGIN = 50;
    private static final float LINE_HEIGHT = 20;

    // 🎯 Méthode principale pour générer le procès-verbal PDF
    public static void genererPV(String matricule, String outputPath) throws Exception {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            // 🎓 Récupérer les données de l’étudiant en base
            Object[] data = recupererDonneesEtudiant(matricule);
            if (data == null) throw new Exception("Aucun étudiant trouvé avec ce matricule");

            // ✒️ Commencer à écrire dans le PDF
            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                float y = PAGE_HEIGHT - MARGIN;

                // 📌 En-tête
                ecrireTexteCentre(content, "ECOLE NATIONALE D'INFORMATIQUE", FONT_SOUS_TITRE, 12, y -= LINE_HEIGHT);
                ecrireTexteCentre(content, "PROCÈS-VERBAL DE SOUTENANCE", FONT_TITRE, 16, y -= LINE_HEIGHT * 2);

                // 🎓 Niveau et type de diplôme
                String niveau = (String) data[2];
                String typeDiplome = niveau.matches("L[1-3]") ? "LICENCE PROFESSIONNELLE" : "MASTER";
                ecrireTexteCentre(content, "SOUTENANCE DE FIN D'ÉTUDES POUR L'OBTENTION DU DIPLÔME DE " + typeDiplome, FONT_SOUS_TITRE, 14, y -= LINE_HEIGHT * 1.5f);

                // 📚 Mention et parcours
                ecrireTexteGauche(content, "Mention : Informatique", y -= LINE_HEIGHT);
                String parcours = getParcoursComplet((String) data[3]);
                ecrireTexteGauche(content, "Parcours : " + parcours, y -= LINE_HEIGHT * 2);

                // 👤 Informations étudiant (sans civilité)
                String nomComplet = data[1] + " " + data[0];  // Prénom + Nom
                ecrireTexteGauche(content, nomComplet + " a soutenu publiquement son mémoire de fin d'études pour l'obtention du diplôme de " + typeDiplome, y -= LINE_HEIGHT * 1.5f);

                // 📝 Note
                int note = (int) data[4];
                String texteNote = "Après délibération, le jury a attribué la note de " + note + "/20 (" + convertirNoteEnLettres(note) + " sur vingt)";
                ecrireTexteGauche(content, texteNote, y -= LINE_HEIGHT * 2);

                // 👥 Composition du jury
                ecrireTexteCentre(content, "COMPOSITION DU JURY", FONT_SOUS_TITRE, 14, y -= LINE_HEIGHT * 1.5f);
               
                //for (int i = 6; i < data.length; i++) {
                    if (data[6] != null && !((String) data[6]).isEmpty()) {
                        ecrireTexteGauche(content, (String) data[6], y -= LINE_HEIGHT);
                    }
                    if (data[7] != null && !((String) data[7]).isEmpty()) {
                        ecrireTexteGauche(content, (String) data[7], y -= LINE_HEIGHT);
                    }
                    if (data[8] != null && !((String) data[8]).isEmpty()) {
                        ecrireTexteGauche(content, (String) data[8], y -= LINE_HEIGHT);
                    }
                    if (data[9] != null && !((String) data[9]).isEmpty()) {
                        ecrireTexteGauche(content, (String) data[9], y -= LINE_HEIGHT);
                    }
               // }

                // 🖊️ Signature
                y = MARGIN + LINE_HEIGHT * 3;
                ecrireTexteCentre(content, "Fait à [Ville], le [Date]", FONT_SIGNATURE, 10, y -= LINE_HEIGHT);
                ecrireTexteCentre(content, "Le Président du Jury", FONT_SIGNATURE, 10, y -= LINE_HEIGHT);

                // ✅ Ne pas oublier de fermer le stream !
                content.close();
            }

            // 📁 Sauvegarde finale du document
            document.save(new File(outputPath));
        }
    }

    // 📦 Requête SQL pour récupérer toutes les données nécessaires
    private static Object[] recupererDonneesEtudiant(String matricule) throws SQLException {
        String sql = "SELECT E.nom, E.prenom, E.niveau, E.parcours, S.note, S.date_sout, " +
                "CONCAT('Président : ', P1.nomProf, ' ', P1.prenomProf, ', ', P1.grade), " +
                "CONCAT('Examinateur : ', P2.nomProf, ' ', P2.prenomProf, ', ', P2.grade), " +
                "CONCAT('Rapporteur interne : ', P3.nomProf, ' ', P3.prenomProf, ', ', P3.grade), " +
                "IFNULL(CONCAT('Rapporteur externe : ', S.rapporteur_ext), '') " +
                "FROM ETUDIANT E " +
                "JOIN SOUTENIR S ON E.matricule = S.matricule " +
                "LEFT JOIN PROFESSEUR P1 ON S.president = P1.nomcomplet " +
                "LEFT JOIN PROFESSEUR P2 ON S.examinateur = P2.nomcomplet " +
                "LEFT JOIN PROFESSEUR P3 ON S.rapporteur_int = P3.nomcomplet " +
                "WHERE E.matricule = ?";

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestionsoutenance", "root", "");
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, matricule);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // 🗂️ Index bien alignés avec le code PDF
                return new Object[]{
                        rs.getString(1), rs.getString(2), rs.getString(3),
                        rs.getString(4), rs.getInt(5), rs.getDate(6),
                        rs.getString(7), rs.getString(8), rs.getString(9), rs.getString(10)
                };
            }
        }
        return null;
    }

    // 📘 Traduction du code parcours
    private static String getParcoursComplet(String code) {
        return switch (code) {
            case "GB" -> "Génie Logiciel et Bases de Données";
            case "IG" -> "Informatique Générale";
            case "SR" -> "Administrateur Système et Réseau";
            default -> code;
        };
    }

    // 🔡 Conversion d’un entier vers sa version écrite en lettres
    private static String convertirNoteEnLettres(int note) {
        String[] nombres = {"zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept",
                "huit", "neuf", "dix", "onze", "douze", "treize", "quatorze",
                "quinze", "seize", "dix-sept", "dix-huit", "dix-neuf", "vingt"};
        return note >= 0 && note <= 20 ? nombres[note] : String.valueOf(note);
    }

    // 📍 Méthode utilitaire pour écrire du texte centré
    private static void ecrireTexteCentre(PDPageContentStream content, String texte,
                                          PDType1Font font, float taille, float y) throws IOException {
        float texteWidth = font.getStringWidth(texte) / 1000 * taille;
        float x = (PAGE_WIDTH - texteWidth) / 2;
        content.setFont(font, taille);
        content.beginText();
        content.newLineAtOffset(x, y);
        content.showText(texte);
        content.endText();
    }

    // 📍 Méthode utilitaire pour écrire du texte aligné à gauche
    private static void ecrireTexteGauche(PDPageContentStream content, String texte, float y) throws IOException {
        content.setFont(FONT_TEXTE, 12);
        content.beginText();
        content.newLineAtOffset(MARGIN, y);
        content.showText(texte);
        content.endText();
    }
}