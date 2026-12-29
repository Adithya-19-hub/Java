// Generic class in java.
class Employee<T> {
    protected T empId; // Here empId works with any dataType.
    String empName;

    void work() {
        System.out.println("Employee is working");
    }
}


public class Fun {
    public static void main(String[] args) {
        Employee<Integer> a = new Employee<>();

        a.empId = 101;
    }
}