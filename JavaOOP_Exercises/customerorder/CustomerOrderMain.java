package customerorder;

import java.time.LocalDate;

public class CustomerOrderMain {
    public static void main(String[] args) {
       
        CustomerOrder order1 = new CustomerOrder("ORD001", "Rosalinsa Cua", LocalDate.of(2025, 10, 23));
        System.out.println("Basic Customer Order:");
        order1.displayOrderInfo();

        System.out.println("\n---------------------\n");

        OnlineOrder onlineOrder = new OnlineOrder(
                "ORD002", "Kaye Rodriguez", LocalDate.of(2025, 10, 22),
                "Prk. 12, Golden Planes Monkayo", "TRACK12345"
        );

        System.out.println("Online Order:");
        onlineOrder.displayOrderInfo();

        onlineOrder.updateTrackingStatus("Shipped");
        onlineOrder.updateTrackingStatus("Out for Delivery");
        onlineOrder.updateTrackingStatus("Delivered");
    }
}

