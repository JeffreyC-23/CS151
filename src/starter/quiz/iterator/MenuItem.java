package starter.quiz.iterator;

import java.util.*;

public class MenuItem implements Comparable<MenuItem> {
	String 	name;
	String 	description;
	boolean vegetarian;
	double 	price;
	String 	m_id;
	static Comparator<MenuItem> m_comp = Comparator.comparing(MenuItem::toString) ;
 
	// CSTR
	public MenuItem(String name, 
	                String description, 
	                boolean vegetarian, 
	                double price,
					String id ) 
	{
		this.name = name;
		this.description = description;
		this.vegetarian = vegetarian;
		this.price = price;
		this.m_id = id ;
	}

	static void setComparator( Comparator<MenuItem> comp ) {
		m_comp = comp;
	}

	@Override
	public int compareTo (MenuItem o) {
		return m_comp.compare(this, o); // must use m_comp
	}

	@Override
	public boolean equals (Object o) {
		MenuItem that = (MenuItem) o;
		return this.compareTo ( (MenuItem) o ) == 0 ;
	}
  

	public String getName() {
		return name;
	}
  
	public String getDescription() {
		return description;
	}
  
	public double getPrice() {
		return price;
	}
  
	public boolean isVegetarian() {
		return vegetarian;
	}

	@Override
    public String toString () {
		String s = m_id + ": " + getName() + ", " + getPrice() ;
		s +=  "\n------------- " + getDescription() + "\n";
		return s ;
    }
}
