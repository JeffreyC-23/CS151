package starter.decorator.starbuzz;

import java.util.*;

public class Demo {
 
	public static void main(String args[]) {
		Beverage b1 = new Espresso();
		Beverage b2 = new DarkRoast();
		Beverage b3 = new HouseBlend();
		List<Beverage> list = Arrays.asList (b1,b2,b3) ;
 
		System.out.println("Before adding Condiments:");
		for (Beverage b: list ) {
			System.out.println(b);
		}
		b1 = new Milk(b1);

		b2 = new Mocha(b2);
		b2 = new Mocha(b2);
		b2 = new Whip(b2);
 
		b3 = new Soy(b3);
		b3 = new Mocha(b3);
		b3 = new Whip(b3);


		list = Arrays.asList (b1,b2,b3) ;
		System.out.println("After adding Condiments:");
		for (Beverage b: list ) {
			System.out.println(b);
		}
	}
}
