package starter.quiz.iterator;

import java.util.Iterator;

abstract class Menu implements Iterable <MenuItem> {

	// to be overriden
    abstract public void addItem(String name, String description,
                        boolean vegetarian, double price ) ;

	@Override
	public String toString () {
		String s = "";
		for (MenuItem m:this) {
			s += m.toString() + "\n";
		}
		return s;
	}
}
