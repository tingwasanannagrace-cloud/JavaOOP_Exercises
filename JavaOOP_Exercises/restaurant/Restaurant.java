package restaurant;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {
    private List<MenuItem> menuItems;

    public Restaurant() {
        menuItems = new ArrayList<>();
    }

    public List<MenuItem> getMenuItems() { return menuItems; }
    public void setMenuItems(List<MenuItem> menuItems) { this.menuItems = menuItems; }
  
    public void addItem(MenuItem item) {
        menuItems.add(item);
    }
    
    public void removeItem(String itemName) {
        menuItems.removeIf(item -> item.getName().equalsIgnoreCase(itemName));
    }
    public double calculateAverageRating() {
        if (menuItems.isEmpty()) return 0.0;
        double total = 0;
        for (MenuItem item : menuItems) {
            total += item.getRating();
        }
        return total / menuItems.size();
    }
}




    

