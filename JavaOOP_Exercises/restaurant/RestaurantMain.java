package restaurant;

public class RestaurantMain {
    public static void main(String[] args) {
        Restaurant resto = new Restaurant();

        MenuItem item1 = new MenuItem("Chicken Adobo", 60.0, 4.5);
        MenuItem item2 = new MenuItem("Beef Kare-Kare", 200.0, 4.8);
        MenuItem item3 = new MenuItem("Pinakbet", 50.0, 4.2);

        resto.addItem(item1);
        resto.addItem(item2);
        resto.addItem(item3);

        System.out.println("Menu:");
        for (MenuItem item : resto.getMenuItems()) {
            System.out.println(item);
        }

        System.out.println("\nAverage Rating: " + resto.calculateAverageRating());

        resto.removeItem("beef Kare-Kare");
        System.out.println("\nMenu after removing Pancit Canton:");
        for (MenuItem item : resto.getMenuItems()) {
            System.out.println(item);
        }

        System.out.println("\nUpdated Average Rating: " + resto.calculateAverageRating());
    }
}



