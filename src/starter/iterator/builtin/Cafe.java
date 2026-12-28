package starter.iterator.builtin;


import java.util.*;

public class Cafe {

	public static void main(String args[]) {
		PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
		DinerMenu dinerMenu = new DinerMenu();
		
		// with iterators
		Iterator<String> pancakeIterator = pancakeHouseMenu.createIterator();
		Iterator<String>  dinerIterator = dinerMenu.createIterator();

		UnitTest.printTitle ("Print MENU (with iterators)");
		System.out.println("\nBREAKFAST/LUNCH");
		UnitTest.printMenuWithIterator(pancakeIterator);

		System.out.println("\nDINER");
		UnitTest.printMenuWithIterator(dinerIterator); 


		UnitTest.printTitle ( "Print MENU (with Enhanced For Loop)");
        System.out.println("BREAKFAST/LUNCH");
        UnitTest.printMenuWithEnhacedForLoop (pancakeHouseMenu);

        System.out.println("DINER");
        UnitTest.printMenuWithEnhacedForLoop ( dinerMenu );
	}
 
	public static void printMenu( Menu menu) {
        for ( String s : menu ) {
            System.out.println( s );
        }
	}

	public static void printMenu(Iterator<String> iterator) {
		while (iterator.hasNext()) {
			String menuItem = (String)iterator.next();
			System.out.println(menuItem);
		}
	}
}
