// Our first interface in java.
interface Employee {
    // String name; // throws error because every variable in the interface is public static final implicitly.

    String name = "Adithya";
    int empId = 101;

    // Abstract method's
    void work();
    void discuss();

    // Default method's(Java 8th version)
    default void employeeIdentity() {
        System.out.println("Employee's name is adithya and employee's id is EMP-1002");
    }

    // static method's
    static void employeeCompany() {
        System.out.println("I am the static method inside the interface");
    }

    private void employeeBank() {
        System.out.println("BankAccount: UBIN");
        System.out.println("Acc.No: 1986220100567069");
    }
}

class Developer implements Employee {
    @Override
    public void work() {
        System.out.println("Employee's are working.....");
    }
    
    @Override
    public void discuss() {
        System.out.println("Employee's are discussing.....");
    }

    @Override
    public void employeeIdentity() {
        System.out.println("I am overrided");
    }
}


public class Inheritance {
    public static void main(String[] args) {
        Developer a = new Developer();
        // JVM creates the stack frame for the main method and pushes on the stack frame.
        // and JVM creates one more stack frame when the method work() invokes and it pushes on the top of the main stack frame.
        // work() method executes......
        // As execution get's complete, the stack frame for method work() pop-out from the stack.
        // Now JVM creates one more stack frame for the method employeeIdentity() and pushes on top of the main frame.
        // employeeIdentity() method executes......
        // As executes get's complete, the stack frame for method employeeIdentity() pop-out from the stack.
        a.work();
        a.employeeIdentity();
        Employee.employeeCompany();
    }
}