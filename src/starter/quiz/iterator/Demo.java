package starter.quiz.iterator;

import java.util.*;

public class Demo {
	public static void main(String args[]) {
		PancakeHouseMenu pancakeHouseMenu = new PancakeHouseMenu();
		DinerMenu dinerMenu = new DinerMenu();
		Waitress waitress = new Waitress();
		waitress.addAll(pancakeHouseMenu);
		waitress.addAll(dinerMenu);

		Comparator<MenuItem> comp = Comparator.comparing(MenuItem::toString);
		MenuItem.setComparator(comp);
		System.out.println (waitress);
		MenuItem.setComparator(comp.reversed());
		System.out.println (waitress);
	}
}
