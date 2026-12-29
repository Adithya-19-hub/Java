// Custom Exception.
class BankException extends RuntimeException {
    BankException(String message) {
        super(message);
        System.out.println("Custom exception triggered..........");
    }
}

// Abstract class
abstract class BankAccount {
    protected String accountNumber;
    protected double currentBalance;

    BankAccount(String accNo, double bals) {
        accountNumber = accNo;
        if(bals <= 0) {
            throw new BankException("Dear User!, Your initial balance should not be zero");
        }
        currentBalance = bals;
    }

    // Concreate method to deposit amount in the account.
    public void deposit(double depositAmount) throws BankException {
        if (depositAmount <= 0) {
            throw new BankException("Dear User!, Your deposit amount should not be less or equal to zero");
        }
        currentBalance += depositAmount; // Adding the deposited amount to the balance.
        System.out.println("Dear User!, Your amount " + depositAmount + " deposited succefully in your account");
    }

    // Abstract method's
    abstract void withdraw(double amount) throws BankException;
}

// Concreate sub-class
class SavingsAccount extends BankAccount {
    private double minimumBalance;
    // private double updatedBalance;

    SavingsAccount(String accNo, double balans, double miniBalans) {
        super(accNo, balans);
        minimumBalance = miniBalans;
    }

    @Override
    void withdraw(double amount) throws BankException {
        // Defining own custom method logic.
        if (amount <= 0) {
            throw new BankException("Dear User!, Your requested withdrawal amount is less than or equal to zero");
        } else if (amount < minimumBalance) {
            throw new BankException("Dear User!, Your requested withdrawal amount is less than minimum amount");
        }
        // updatedBalance = amount - currentBalance;
        currentBalance -= amount;
        System.out.println("Dear User!, Your amount " + amount + " has been withdrawn succesufully from your account");
    }
}

// Second concreate class.
class CurrentAccount extends BankAccount {
    private double overdraftlimit;

    CurrentAccount(String accNo, double balans, double draftlimit) {
        super(accNo, balans);
        overdraftlimit = draftlimit;
    }

    @Override
    void withdraw(double amount) throws BankException {
        // Defining own custom method logic.
        if (amount <= 0) {
            throw new BankException("Dear User!, Your requested withdrawal amount is less than or equal to zero");
        } else if (amount > currentBalance || amount > overdraftlimit) {
            throw new BankException("Dear User!, Your requested withdrawal amount is exceeded with overdraftlimit and exceeded with currentBalance");
        }
        amount -= currentBalance;
    }
}

public class Exam {
    public static void main(String[] args) {
        // Opening an Saving's account.
        SavingsAccount sbi = new SavingsAccount("162922010002344", 10000.00, 500);
        sbi.deposit(10000.00);
        try {
            sbi.withdraw(2000);
        }
        catch(BankException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(sbi.currentBalance);
        System.out.println("Code completed.........");
    }
}