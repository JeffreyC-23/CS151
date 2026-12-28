package starter.Enum.pizza;

import java.util.*;

/*
	Use the enum class to revamp the PizzaStore instead of using decorator arrpoach.
    What will be the advantage and disadvantage?

*/

class Item {
	public String name;
	public double cost;

	public Item(String n, double c) {
		name = n;
		cost = c;
	}
}

public class Pizza {
	Crust m_crust;
	ArrayList<Topping> m_toppings = new ArrayList<>();

	public Pizza(Crust c) {
		// xxx your codes
		this.m_crust = c;
	}

	public void addTopping(Topping t) {
		// xxx your codes
		m_toppings.add(t);
	}

	public double cost() {
		// xxx your codes
		double totalCost = m_crust.cost;
		for (Topping topping : m_toppings) {
			totalCost += topping.cost;
		}
		return totalCost;
	}

	@Override
	public String toString() {
		// xxx your codes
		StringBuilder description = new StringBuilder(m_crust.name);

		for (Topping t : m_toppings) {
			description.append(", ").append(t.name.toLowerCase());
		}
		
		return description.toString();
		
	}
}
