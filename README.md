# Resume Builder (Java Swing + iTextPDF)

A simple Resume Builder desktop application built using Java Swing for the UI and iTextPDF for generating professional resume PDFs.

## Features

* User-friendly GUI built with Java Swing
* Collects basic resume details (Name, Email, Phone, Education, Experience, Skills)
* Generates a clean, formatted PDF Resume
* Uses iTextPDF library for PDF generation
* Allows users to choose the save location for the PDF

## Project Structure

ResumeBuilder/
├── lib/ – iTextPDF library
├── src/com/resume/builder/
│   ├── ResumeBuilder.java – Main Swing GUI class
│   ├── PDFGenerator.java – Handles PDF creation using iText
│   └── ResumeData.java – Data model class
└── bin/ – Compiled .class files

## Technologies Used

* Java (JDK 8 or higher)
* Swing (GUI)
* iTextPDF 5.5.13.3

## How to Run

1. Open Command Prompt in the project directory
2. Compile the Java files
   javac -d bin -cp ".;lib/itextpdf-5.5.13.3.jar" src/com/resume/builder/*.java
3. Run the application
   java -cp ".;lib/itextpdf-5.5.13.3.jar;bin" com.resume.builder.ResumeBuilder

## Output

* A GUI window opens to input resume details
* Click “Generate Resume PDF”
* Choose a save location
* PDF Resume generated successfully

## Learning Highlights

* Swing GUI and event handling
* Integration of external JAR (iTextPDF)
* Dynamic PDF generation
* Understanding packages and classpath setup

## Future Enhancements

* Add Resume Preview before saving
* Support multiple resume templates
* Add profile photo upload
* Export to DOCX format

## Author

V VAMSHI
Email: vaddevamshi50@gmail.com

## License

This project is licensed under the MIT License.
