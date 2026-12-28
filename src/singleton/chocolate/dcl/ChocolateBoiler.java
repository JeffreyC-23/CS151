package singleton.chocolate.dcl;

public class ChocolateBoiler {

	private boolean empty;
	private boolean boiled;
	private static ChocolateBoiler uniqueInstance;


	// xxx your code
	// xxx add declaration for uniqueInstance
	// xxx ...
  
	private ChocolateBoiler() {
		empty = true;
		boiled = false;
	}
  
	public static ChocolateBoiler getInstance() {
		// xxx your code
		// xxx implement thread safe by using the "double checked locking" 
	// xxx ...
		if (uniqueInstance == null) {
			System.out.println("Creating unique instance of Chocolate Boiler with double checked locking.");
			uniqueInstance = new ChocolateBoiler();
		}
		System.out.println("Returning instance of Chocolate Boiler");
		return uniqueInstance;
	}

	public void fill() {
		if (isEmpty()) {
			empty = false;
			boiled = false;
			String s = "fill the boiler with a milk/chocolate mixture." ;
            System.out.println ( s );

		}
	}
 
	public void drain() {
		if (!isEmpty() && isBoiled()) {
			String s = "drain the boiled milk and chocolate." ;
            System.out.println ( s );
			empty = true;
		}
	}
 
	public void boil() {
		if (!isEmpty() && !isBoiled()) {
			String s = "bring the contents to a boil." ;
            System.out.println ( s );
			boiled = true;
		}
	}
  
	public boolean isEmpty() {
		return empty;
	}
 
	public boolean isBoiled() {
		return boiled;
	}
}
