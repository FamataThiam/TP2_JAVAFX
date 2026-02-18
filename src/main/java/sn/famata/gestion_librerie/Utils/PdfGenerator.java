package sn.famata.gestion_librerie.Utils;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.LineSeparator;
import com.itextpdf.kernel.pdf.canvas.draw.SolidLine;
import com.itextpdf.layout.properties.TextAlignment;

import sn.famata.gestion_librerie.Model.Emprunt;

import java.io.File;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class PdfGenerator {

    public static void genererFicheEmprunt(Emprunt emprunt) {

        try {

            if (emprunt == null) {
                System.out.println("Emprunt null !");
                return;
            }

            // 📂 Dossier personnalisé
            String dossier = "C:\\Users\\HP\\Desktop\\L3GL\\JAVA\\Exercices\\FichePdf";

            // Créer le dossier s'il n'existe pas
            File dir = new File(dossier);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Nom du fichier
            String fileName = "Fiche_Emprunt_" + emprunt.getId() + ".pdf";
            String path = dossier + File.separator + fileName;

            PdfWriter writer = new PdfWriter(path);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

            // ===== Titre =====
            Paragraph titre = new Paragraph("FICHE D'EMPRUNT")
                    .setBold()
                    .setFontSize(18)
                    .setTextAlignment(TextAlignment.CENTER);

            document.add(titre);
            document.add(new Paragraph("\n"));
            document.add(new LineSeparator(new SolidLine()));
            document.add(new Paragraph("\n"));

            // ===== Informations =====
            document.add(new Paragraph("Nom et prénom : "
                    + emprunt.getEtudiant().getNom() + " "
                    + emprunt.getEtudiant().getPrenom()));

            document.add(new Paragraph("Matricule : "
                    + emprunt.getEtudiant().getMatricule()));

            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Titre du livre : "
                    + emprunt.getLivre().getTitre()));

            document.add(new Paragraph("ISBN : "
                    + emprunt.getLivre().getIsbn()));

            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Date d'emprunt : "
                    + emprunt.getDateEmprunt().format(formatter)));

            document.add(new Paragraph("Date de retour prévue : "
                    + emprunt.getDateRetour().format(formatter)));

            document.add(new Paragraph("\n"));

            document.add(new Paragraph("Bibliothèque : Bibliothèque Universitaire"));

            document.add(new Paragraph("Date de génération : "
                    + LocalDate.now().format(formatter)));

            document.add(new Paragraph("\n\nSignature : _________________________"));

            document.close();

            System.out.println("PDF généré avec succès !");
            System.out.println("Chemin : " + path);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
