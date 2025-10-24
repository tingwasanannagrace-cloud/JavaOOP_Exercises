package employee;

public class Employee {
    String name;
    String jobTitle;
    double salary;

    public Employee(String name, String jobTitle, double salary) {
        this.name = name;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    public void updateSalary(double percentIncrease) {
        salary += salary * percentIncrease / 100;
    }

    public double getSalary() {
        return salary;
    }
}
    

