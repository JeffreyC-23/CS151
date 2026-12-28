package starter.iterator.builtin;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.*;

public class PancakeHouseMenu implements Menu {
	ArrayList<String> menuItems; // xxx must use  ArrayList to store menu items

	public PancakeHouseMenu() {
		menuItems = new ArrayList<String>();
    
		addItem("K&B's Pancake Breakfast");
		addItem("Regular Pancake Breakfast");
		addItem("Blueberry Pancakes");
		addItem("Waffles");
	}

	public void addItem(String name)
	{
		menuItems.add(name);
	}
 
	public ArrayList<String> getMenuItems() {
		return menuItems;
	}
  
    @Override
    public Iterator<String> iterator() {
		// xxx your code
		// xxx the iteration order must be alphabetically increasing
    	List<String> sortedList = new ArrayList<>(menuItems);
        Collections.sort(sortedList);
        return sortedList.iterator();
    }

	@Override
	public Iterator<String> createIterator() {
		// xxx your code
		// xxx the iteration order must be the insertion order
        return menuItems.iterator();

	}
  
	public String toString() {
		return "Pancake House Menu";
	}

	// other menu methods here
}
