package customerorder;

import java.time.LocalDate;

public class OnlineOrder extends CustomerOrder {
    private String deliveryAddress;
    private String trackingNumber;
    private String trackingStatus;

    
    public OnlineOrder(String orderID, String customer, LocalDate orderDate,
                       String deliveryAddress, String trackingNumber) {
        super(orderID, customer, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
        this.trackingStatus = "Processing"; // default initial status
    }

   
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public String getTrackingStatus() {
        return trackingStatus;
    }


    public void updateTrackingStatus(String newStatus) {
        this.trackingStatus = newStatus;
        System.out.println("Tracking status updated to: " + newStatus);
    }

    public long calculateDeliveryTime() {
        
        if (deliveryAddress.toLowerCase().contains("local")) {
            return 2;
        } else {
            return 5;
        }
    }

   
    @Override
    public void displayOrderInfo() {
        super.displayOrderInfo();
        System.out.println("Delivery Address: " + deliveryAddress);
        System.out.println("Tracking Number: " + trackingNumber);
        System.out.println("Tracking Status: " + trackingStatus);
        System.out.println("Estimated Delivery Time: " + calculateDeliveryTime() + " days");
    }
}

