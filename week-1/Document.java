public interface Document {
    void open();
    void save();
}
// WordDocument.java
public class WordDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening Word Document (.docx)...");
    }

    @Override
    public void save() {
        System.out.println("Saving Word Document...");
    }
}

// PdfDocument.java
public class PdfDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening PDF Document (.pdf)...");
    }

    @Override
    public void save() {
        System.out.println("Saving PDF Document...");
    }
}

// ExcelDocument.java
public class ExcelDocument implements Document {
    @Override
    public void open() {
        System.out.println("Opening Excel Document (.xlsx)...");
    }

    @Override
    public void save() {
        System.out.println("Saving Excel Document...");
    }
}
// DocumentFactory.java (The Abstract Creator)
public abstract class DocumentFactory {
    // The Factory Method
    public abstract Document createDocument();
    
    // Optional: A method that uses the factory method
    public void newDocument() {
        Document doc = createDocument();
        doc.open();
        doc.save();
    }
}

// WordFactory.java
public class WordFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new WordDocument();
    }
}

// PdfFactory.java
public class PdfFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new PdfDocument();
    }
}

// ExcelFactory.java
public class ExcelFactory extends DocumentFactory {
    @Override
    public Document createDocument() {
        return new ExcelDocument();
    }
}

public class Main {
    public static void main(String[] args) {
        System.out.println("--- Testing Factory Method Pattern ---");

        // 1. Create a Word Document using the Word Factory
        DocumentFactory wordFactory = new WordFactory();
        Document myWordDoc = wordFactory.createDocument();
        System.out.println("Testing Word:");
        myWordDoc.open();
        myWordDoc.save();
        System.out.println();

        // 2. Create a PDF Document using the PDF Factory
        DocumentFactory pdfFactory = new PdfFactory();
        System.out.println("Testing PDF via Factory's built-in workflow:");
        // Using the inherited workflow method to show how factories can encapsulate logic
        pdfFactory.newDocument(); 
        System.out.println();

        // 3. Create an Excel Document using the Excel Factory
        DocumentFactory excelFactory = new ExcelFactory();
        Document myExcelDoc = excelFactory.createDocument();
        System.out.println("Testing Excel:");
        myExcelDoc.open();
    }
}

