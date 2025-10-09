package pz3;

import java.io.Serializable;

public class Employee implements Serializable {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public double calculateBonus() {
        return salary * 0.10;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }
}