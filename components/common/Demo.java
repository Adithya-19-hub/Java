// Custom class
class Employee {
    // These two variables are inside the class scope.
    int empId; // -> 0
    String empName; // null.
}

public class Demo {
    // In java, static block does not contain name, and it executes even before the
    // main() method invokes or executes. if the superclass and sub-class is having
    // the static blocks then JVM will ensure to invoke the super-class static block
    // first before sub-class static block executes.
    // static blocks can not access instance variables/ instance methods because
    // object reference is required to access.
    // A class can contain multiple static blocks and those static blocks executes
    // one by one in top-to-bottom. and static blocks executes in <clinit> method
    // during initialization phase only one time per class.
    // static blocks can be used to initialize the values to static fields.

    // static block.
    static {
        System.out.println("Good Night");
    }

    static {
        System.out.println("Good Morning");
    }
    static {
        System.out.println("Good Afternoon");
    }

    public static void main(String[] args) {
        // Local variable
        int a = 10;
        System.out.println(a); // 10


        int b; // Value is not initialized to variable b
        // System.out.println(b); // throws a compilation-error.

        String c = null; // Here No any object is created on the heap, because variable c is holding null literal and it represents absence of object reference.
        System.out.println(c); // null

        // De-refrencing
        // System.out.println(c.length()); // Causes run-time error NullPointerException

        // int d = null; // Javac will not even compile code because of assigning null to the primitive datatype.

        int[] arr = null;
        System.out.println(arr);
    }
}