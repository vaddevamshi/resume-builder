package com.resume.builder;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;
import java.io.FileOutputStream;

public class PDFGenerator {

    public static void createPDF(ResumeData data, String filePath) {
        try {
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            Font titleFont = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);
            Font sectionFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
            Font textFont = new Font(Font.FontFamily.HELVETICA, 12);

            document.add(new Paragraph(data.getName(), titleFont));
            document.add(new Paragraph(data.getEmail() + " | " + data.getPhone(), textFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Education", sectionFont));
            document.add(new Paragraph(data.getEducation(), textFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Experience", sectionFont));
            document.add(new Paragraph(data.getExperience(), textFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Skills", sectionFont));
            document.add(new Paragraph(data.getSkills(), textFont));

            document.close();
            System.out.println("Resume PDF created successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
