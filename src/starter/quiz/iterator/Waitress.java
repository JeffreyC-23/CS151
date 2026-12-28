package starter.quiz.iterator;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.*;
 
public class Waitress extends Menu {
	ArrayList<MenuItem>  items = new ArrayList<> ();
 
    public Iterator<MenuItem> iterator() {
		// sort first 
		Collections.sort (items);

		// xxx D: your codes
	 return items.iterator();

    }

	public void addAll(Menu menu ) {
        for (MenuItem m : menu) {
			items.add (m);
        }
	}
	
	@Override
    public void addItem(String name, String description, 
			boolean vegetarian, double price ) {
		// not used for now	
    };

}
