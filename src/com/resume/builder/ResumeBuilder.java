package com.resume.builder;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;

public class ResumeBuilder extends JFrame {
    private JTextField nameField, emailField, phoneField;
    private JTextArea educationArea, experienceArea, skillsArea;
    private JButton generateButton;

    public ResumeBuilder() {
        setTitle("Resume Builder");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Full Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);

        panel.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        panel.add(phoneField);

        panel.add(new JLabel("Education:"));
        educationArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(educationArea));

        panel.add(new JLabel("Experience:"));
        experienceArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(experienceArea));

        panel.add(new JLabel("Skills:"));
        skillsArea = new JTextArea(3, 20);
        panel.add(new JScrollPane(skillsArea));

        generateButton = new JButton("Generate Resume PDF");
        generateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generateResume();
            }
        });

        add(panel, BorderLayout.CENTER);
        add(generateButton, BorderLayout.SOUTH);
    }

    private void generateResume() {
        ResumeData data = new ResumeData();
        data.setName(nameField.getText());
        data.setEmail(emailField.getText());
        data.setPhone(phoneField.getText());
        data.setEducation(educationArea.getText());
        data.setExperience(experienceArea.getText());
        data.setSkills(skillsArea.getText());

        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Save Resume PDF");
        int result = fileChooser.showSaveDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            String filePath = file.getAbsolutePath();
            if (!filePath.endsWith(".pdf")) {
                filePath += ".pdf";
            }

            try {
                PDFGenerator.createPDF(data, filePath);
                JOptionPane.showMessageDialog(this, "Resume PDF generated successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error generating PDF: " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ResumeBuilder().setVisible(true);
        });
    }
}
