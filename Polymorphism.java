// custom-exception
class ExitProcessException extends RuntimeException {
    ExitProcessException(String message) {
        super(message);
    }
}

// Abstract class - ExitProcess.
abstract class ExitProcess {
    protected String employeeId;
    protected String employeeName;
    public static String employeeCompany = "Amazon";

    ExitProcess(String empId, String empName) {
        if (empId == null || empName == null) {
            throw new ExitProcessException("employee id or employee name should not be null value");
        } else if (empId.startsWith("EMP-")) {
            employeeId = empId;
            employeeName = empName;
        } else {
            throw new ExitProcessException("Employee Id must start with the prefix --> EMP-");
        }
    }

    // Concreate method.
    void logExitInitiation() {
        System.out.println("Employee id is: " + employeeId + " and employee name is: " + employeeName);
        System.out.println("Exit Workflow has been started");
    }

    // Abstract method
    public abstract void verifyClearance() throws ExitProcessException;
}

// Intermediate abstract class.
abstract class CleranceChecklist extends ExitProcess {
    boolean isLaptopReturned;
    boolean isIdCardReturned;

    CleranceChecklist(String empId, String empName, boolean laptop, boolean idcard) {
        super(empId, empName);
        isLaptopReturned = laptop;
        isIdCardReturned = idcard;
    }

    // Abstract method
    abstract void calculateFinalSettlement() throws ExitProcessException;
}

// Real Concreate class
class FullTimeEmployeeExit extends CleranceChecklist {
    private int noticePeriodDaysServered;
    private int requiredNoticeDays;
    private double pendingSalary;

    FullTimeEmployeeExit(String empId, String empName, boolean idcard, boolean laptopreturned, int noticedaysserved,
            int reqnoticedays, double pendingsalary) {
        super(empId, empName, idcard, laptopreturned);
        if (pendingsalary >= 0 || reqnoticedays > 0) {
            pendingSalary = pendingsalary;
            requiredNoticeDays = reqnoticedays;
            noticePeriodDaysServered = noticedaysserved;
        } else {
            throw new ExitProcessException(
                    "Pending salary is less than zero and required notice days is less than zero");
        }
    }

    @Override
    public void verifyClearance() throws ExitProcessException {
        if (!isIdCardReturned || !isLaptopReturned) {
            throw new ExitProcessException("Assets are not returned, please return your asset's to the hr team");
        } else {
            System.out.println("All the physical and IT clearances are approved");
        }
    }

    @Override
    void calculateFinalSettlement() throws ExitProcessException {
        verifyClearance();
        while (noticePeriodDaysServered < requiredNoticeDays) {
            pendingSalary = -500;
            noticePeriodDaysServered++;
        }

        if (pendingSalary <= 0) {
            throw new ExitProcessException("Shortfall deduction is exceeded pending dues");
        } else {
            System.out.println(pendingSalary);
        }
    }

}

public class Polymorphism {
    public static void main(String[] args) {
        
    }
}