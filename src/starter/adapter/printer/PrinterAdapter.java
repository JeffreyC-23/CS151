package starter.adapter.printer;

// Adapter 
class PrinterAdapter implements Printer {
    LegacyPrinter legacyPrinter; // the object to be wrapped

	// xxx your code
    // xxx implements the adapter constructor

    // xxx implements the interface Printer
    public PrinterAdapter(LegacyPrinter legacyPrinter) {
        this.legacyPrinter = legacyPrinter;
    }

    // Implements the interface Printer
    @Override
    public void print() {
        legacyPrinter.printDocument();
    }
};
