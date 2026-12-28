package starter.quiz.iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class PancakeHouseMenu extends Menu {
	ArrayList<MenuItem> menuItems;
 
	public PancakeHouseMenu() {
		menuItems = new ArrayList<MenuItem>(); // Internal container
    
		addItem("K&B's Pancake Breakfast", 
			"Pancakes with scrambled eggs, and toast", 
			true,
			2.99);
 
		addItem("Regular Pancake Breakfast", 
			"Pancakes with fried eggs, sausage", 
			false,
			2.99);
 
		addItem("Blueberry Pancakes",
			"Pancakes made with fresh blueberries, and blueberry syrup",
			true,
			3.49);
 
		addItem("Waffles",
			"Waffles, with your choice of blueberries or strawberries",
			true,
			3.59);
	}

	@Override
	public void addItem(String name, String description,
	                    boolean vegetarian, double price)
	{
		String id = "L" + menuItems.size(); 
		MenuItem menuItem = new MenuItem(name, description, vegetarian, price,id);
		menuItems.add(menuItem);
	}
 
	@Override 
	public Iterator<MenuItem> iterator() {
		// xxx C: your codes
		 return menuItems.iterator();
	}
  
}
