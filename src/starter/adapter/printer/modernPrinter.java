package starter.adapter.printer;


class ModernPrinter implements Printer {
	@Override
    public void print() {
        String className = this.getClass().getSimpleName() ;
        String s = className + " is printing a document." ;
        System.out.println (s);
    }
};
