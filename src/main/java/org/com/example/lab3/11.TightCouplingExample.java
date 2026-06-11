package org.com.example.lab3;

// Interface để trừu tượng hóa
interface Printable {
    void print(String message);
}

class ConsolePrinter implements Printable {
    @Override
    public void print(String message) {
        System.out.println(message);
    }
}

class FilePrinter implements Printable {
    @Override
    public void print(String message) {
        // Ghi ra file
        System.out.println("Writing to file: " + message);
    }
}

class Report {
    private final Printable printer; // Phụ thuộc vào interface, không phải class cụ thể
    
    // Dependency Injection qua constructor
    public Report(Printable printer) {
        this.printer = printer;
    }
    
    void generate() {
        printer.print("Generating report...");
    }
}

class TightCouplingExample {
    public static void main(String[] args) {
        Report report = new Report(new ConsolePrinter());
        report.generate();
        
        Report report2 = new Report(new FilePrinter());
        report2.generate();
    }
}
