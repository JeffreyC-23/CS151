package starter.adapter.printer;

// Adapter Design Pattern Example Code

class LegacyPrinter {
	public void printDocument() {
		String className = this.getClass().getSimpleName() ;
        String s = className + " is printing a document." ;
		System.out.println (s);
    }
};

