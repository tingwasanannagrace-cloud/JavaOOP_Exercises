package employee2;

import java.time.LocalDate;

public class Employeemain2{
    public static void main(String[] args) {
        Employee2 emp = new Employee2("Tom", 60000, LocalDate.of(2015, 10, 1));
        System.out.println(emp.name + " has " + emp.getYearsOfService() + " years of service.");
    }
}


    
        
