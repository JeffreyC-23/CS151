package starter.iterator.builtin;


import java.util.Iterator;
import java.util.*;

public class DinerMenu implements Menu {
	static final int MAX_ITEMS = 10;
	int numberOfItems = 0;
	String[] menuItems; // xxx using Array to store menu items
  
	public DinerMenu() {
		menuItems = new String[MAX_ITEMS];
 
		addItem("Vegetarian BLT");
		addItem("BLT");
		addItem("Soup of the day");
		addItem("Hotdog");
		addItem("Steamed Veggies and Brown Rice");
		addItem("Pasta");
	}
  
	public void addItem(String name) 
	{
		if (numberOfItems >= menuItems.length) {
			System.err.println("Sorry, menu is full!  Can't add item to menu");
		} else {
			menuItems[numberOfItems] = name;
			numberOfItems ++;
		}
	}
 
	public String[] getMenuItems() {
		return menuItems;
	}
  
	@Override
	public Iterator<String> iterator() {
		// xxx your code
		// xxx the iteration order must be alphabetically increasing
		List<String> sortedList = Arrays.asList(Arrays.copyOf(menuItems, numberOfItems));
        Collections.sort(sortedList);
        return sortedList.iterator();
	}

	@Override
	public Iterator<String> createIterator() {
		// xxx your code
		// xxx the iteration order must be the insertion order
		return new DinerMenuIterator(menuItems);
	}
 
	public String toString() {
		return "Diner Menu";
	}
	// other menu methods here
}
