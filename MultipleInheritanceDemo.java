interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    @Override
    public void print() {
        System.out.println("MultiFunctionPrinter: Printing document...");
    }

    @Override
    public void scan() {
        System.out.println("MultiFunctionPrinter: Scanning document...");
    }
}

class BasicPrinter implements Printable {
    @Override
    public void print() {
        System.out.println("BasicPrinter: Printing document...");
    }
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print();
        mfp.scan();

        System.out.println();

        BasicPrinter basicPrinter = new BasicPrinter();
        basicPrinter.print();
        // basicPrinter.scan(); // Not supported since BasicPrinter only implements Printable
    }
}
