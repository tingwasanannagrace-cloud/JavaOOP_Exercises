package travelbooking;

public class Reservation {
    private String customerName;
    private String type;   
    private String name;   
    private String date;

   
    public Reservation(String customerName, String type, String name, String date) {
        this.customerName = customerName;
        this.type = type;
        this.name = name;
        this.date = date;
    }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    @Override
    public String toString() {
        return "Reservation{" +
                "Customer='" + customerName + '\'' +
                ", Type='" + type + '\'' +
                ", Name='" + name + '\'' +
                ", Date='" + date + '\'' +
                '}';
    }
}
    

