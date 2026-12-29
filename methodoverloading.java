abstract class Employee {
    protected String empName;
    protected int id;

    Employee(String name, int empId) {
        empName = name;
        id = empId;
    }

    // concreate method.
    void displayInfo() {
        System.out.println("Employee name is: " + empName + " id is: " + id);
    }

    // Abstract method.
    public abstract double calculateSalary();
}

// Sub-class
class Fulltimeemployee extends Employee {
    private double montlySalary;
    private double bonus;

    Fulltimeemployee(String name, int id, double montlySalary, double bonus) {
        super(name, id);
        this.montlySalary = montlySalary;
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return montlySalary + bonus;
    }
}

// sub-class
class ContractEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    ContractEmployee(String name, int id, double amount, int hrsworked) {
        super(name, id);
        hourlyRate = amount;
        hoursWorked = hrsworked;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hoursWorked;
    }
}

public class methodoverloading {
    public static void main(String[] args) {
        // Design payroll module or system that manages multiple employee's (Fulltime,
        // contrast)
        Fulltimeemployee obj1 = new Fulltimeemployee("Adithya", 101, 12000.00, 500.00);
        obj1.displayInfo();
        System.out.println(obj1.calculateSalary());

        ContractEmployee obj2 = new ContractEmployee("Rohit", 202, 300.00, 8);
        obj2.displayInfo();
        System.out.println(obj2.calculateSalary());
    }
}