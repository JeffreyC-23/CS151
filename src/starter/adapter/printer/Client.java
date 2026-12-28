package starter.adapter.printer;

// Adapter Design Pattern Example Code
import java.util.*;

public class Client {
	public static void main(String[] args) {
    	ModernPrinter  printer1 = new ModernPrinter  ( );
    	LegacyPrinter  printer2 = new LegacyPrinter  ( );
    	LegacyPrinter  printer3 = new LegacyPrinter  ( );
    	// Using the Adapter
    	PrinterAdapter adapter2 = new PrinterAdapter ( printer2 );
    	PrinterAdapter adapter3 = new PrinterAdapter ( printer3 );
		List<Printer> arr = Arrays.asList ( printer1,  adapter2,  adapter3 );
		for (Printer p: arr ) {
    		p.print() ;
		}
	}
}

