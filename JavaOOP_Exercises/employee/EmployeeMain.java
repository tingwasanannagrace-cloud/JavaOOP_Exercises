package employee;

public class EmployeeMain {
    public static void main(String[] args) {
        Employee emp = new Employee("Hash", "Developer", 50000);
        System.out.println("Initial salary: $" + emp.getSalary());

        emp.updateSalary(10); 
        System.out.println("Updated salary: $" + emp.getSalary());
    }
}
    

