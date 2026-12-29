// Custom Exception.
class BankException extends RuntimeException {
    BankException(String errorMessage) {
        super(errorMessage);
    }
}

// Abstract class
abstract class BankAccount {
    private int bankAccNo;
    protected double initialBalance;

    BankAccount(int bankAccNo, double iniBalance) {
        this.bankAccNo = bankAccNo;
        initialBalance = iniBalance;
        System.out.println("BankAccount Constructor is called..........");
    }

    abstract void depositAmount(double addBalance) throws BankException;

    abstract void withDrawAmount(double deductBalance) throws BankException;
}

class SavingsAccount extends BankAccount {
    SavingsAccount(int bankAcc, double iniBalance) {
        super(bankAcc, iniBalance);
    }

    @Override
    void depositAmount(double addBalance) throws BankException {
        if (addBalance <= 0) {
            throw new BankException(
                    "Dear User!, Your requested deposit amount should not be less than or equal to zero");
        } else {
            initialBalance += addBalance;
            System.out.println("Dear User!, Your amount has been deposited into your saving's account");
        }
    }

    @Override
    void withDrawAmount(double deductBalance) throws BankException {
        if (deductBalance > initialBalance) {
            throw new BankException("Dear User!, Your withdrawal requested amount is more than your currentBalance");
        } else if (deductBalance <= 0) {
            throw new BankException("Dear User!, Your withdrawal requested amount should not be less than or equal to zero");
        }
        else {
            initialBalance -= deductBalance;
            System.out.println("Dear User!, Your requested amount for withdrawal has been succesufully done");
        }
    }
}


public class PracticeSet {
    public static void main(String[] args) {
        SavingsAccount sbi = new SavingsAccount(1629220100, 1000);
        System.out.println("Initial balance fetching............" + sbi.initialBalance);
        try {
            sbi.depositAmount(-5000);
        }
        catch(BankException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}