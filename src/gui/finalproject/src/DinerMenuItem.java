package gui.finalproject.src;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

public class DinerMenuItem implements MenuItem, Serializable {

	private static final long serialVersionUID = 1L;

	private String title;
	private String itemID;
	private String description;
	private float price;
	private int count;
	private boolean available;
	private boolean current;

	private ArrayList<MenuItem> menuItems = new ArrayList<>(); // Store menu items

	// Constructor
	public DinerMenuItem(String title, String itemID, String description, float price, int count, boolean current) {
		this.title = title;
		this.itemID = itemID;
		this.description = description;
		this.price = price;
		this.count = count;
		this.current = current;
		this.available = count > 0 && current; // Available if count > 0 and current is true
	}

	// Implementation of MenuItem methods
	@Override
	public String getTitle() {
		return title;
	}

	@Override
	public String getItemID() {
		return itemID;
	}

	@Override
	public String getDescription() {
		return description;
	}

	@Override
	public float getPrice() {
		return price;
	}

	@Override
	public int getCount() {
		return count;
	}

	@Override
	public void setCount(int count) {
		this.count = count;
		this.available = count > 0 && current; // Recalculate availability
	}

	@Override
	public boolean isAvailable() {
		return available;
	}

	@Override
	public void setAvailable(boolean available) {
		this.available = available;
	}

	@Override
	public boolean isCurrent() {
		return current;
	}

	@Override
	public void setCurrent(boolean current) {
		this.current = current;
		this.available = count > 0 && current; // Recalculate availability
	}

	@Override
	public String toDataString() {
		return String.format("Diner;%s;%s;%s;%.2f;%d;%b", title, itemID, description, price, count, current);
	}

	@Override
	public void addItem(MenuItem item) {
		menuItems.add(item);
	}

	@Override
	public void removeItem(String itemID) {
		menuItems.removeIf(item -> item.getItemID().equals(itemID));
	}

	@Override
	public Iterator<MenuItem> createIterator() {
		return menuItems.iterator();
	}

	@Override
	public String getMenuType() {
		return "Dinner";
	}

	// Additional helper methods if needed
	@Override
	public int compareTo(MenuItem other) {
		return this.title.compareTo(other.getTitle());
	}

	@Override
	public String toString() {
		return String.format("Diner MenuItem: %s (ID: %s) - %s, $%.2f, %d available", title, itemID, description, price,
				count);
	}

	@Override
	public void incrementCount() {
		this.count++;
	}

	@Override
	public void decrementCount() {
		this.count--;
	}

	@Override
	public void setTitle(String trim) {
		this.title = title;

	}

	@Override
	public void setDescription(String trim) {
		this.description = description;
	}

	@Override
	public void setPrice(float parseFloat) {
		this.price = price;
	}

	
}
