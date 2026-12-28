package gui.finalproject.src;

import java.util.List;
import java.util.stream.Collectors;
import java.util.Iterator;
	
public class MenuManager {

    private List<MenuItem> menu;

    public MenuManager() {
        this.menu = cafe.DB.getMenu();
    }

    public List<MenuItem> searchMenuItems(String keyword) {
        return menu.stream()
            .filter(item -> item.getTitle().contains(keyword) || item.getDescription().contains(keyword))
            .collect(Collectors.toList());
    }

    public List<MenuItem> sortMenuItemsByField(String field) {
        return menu.stream()
            .sorted((m1, m2) -> {
                switch (field.toLowerCase()) {
                    case "title":
                        return m1.getTitle().compareTo(m2.getTitle());
                    case "price":
                        return Float.compare(m1.getPrice(), m2.getPrice());
                    default:
                        throw new IllegalArgumentException("Invalid field for sorting");
                }
            })
            .collect(Collectors.toList());
    }

	public void addMenuItem(MenuItem newItem) {
		// TODO Auto-generated method stub
		 menu.add(newItem);
		    
		    // Save the updated menu to the cafe singleton
		  //  cafe.DB.addMenuItem(newItem);
	}
}
