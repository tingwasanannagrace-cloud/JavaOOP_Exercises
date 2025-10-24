package employee2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Employee2 {
    String name;
    double salary;
    LocalDate hireDate;

    public Employee2(String name, double salary, LocalDate hireDate) {
        this.name = name;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public long getYearsOfService() {
        return ChronoUnit.YEARS.between(hireDate, LocalDate.now());
    }
}

    

