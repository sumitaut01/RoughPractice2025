package oopsbank.rough;

/**
 * Abstract bank account holding an account number and balance, with an abstract
 * {@code withdraw(double)} that every account type must implement. The two
 * concrete subclasses in this file ({@code SavigngsAccount} and
 * {@code CheckinsAccount}) show the same method behaving differently - one
 * enforces a minimum balance, the other does not. No main method; see
 * {@code BankTester}.
 */
public abstract class Account {

    int accountNumber;
    double accountBalance;

    public Account(int accountNumber, double accountBalance) {
        this.accountNumber = accountNumber;
        this.accountBalance = accountBalance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
    public double getAccountBalance() {
        return accountBalance;
    }

    protected void adjustBalance(double amount){
        accountBalance=accountBalance+amount;
    }


    // Abstract method: each account type must define its own withdrawal rules.
    public abstract void withdraw(double money);

}


 // Savings account: enforces a minimum balance of 500 before allowing a withdrawal.
 class SavigngsAccount extends  Account{

    int MIN_BAL=500;


     public SavigngsAccount(int accountNumber, double accountBalance) {
         super(accountNumber, accountBalance);
     }

     @Override
     public void withdraw(double money) {
         // Guard: the balance must stay at/above MIN_BAL after the withdrawal.
         if(getAccountBalance()-money< MIN_BAL) {
             throw new RuntimeException("Balance of 500 is required. Aborting thetransaction");
         }
         else if (money <= 0)
         {
             throw new RuntimeException("Withdrawal amount should be more than 0");
         }

         else
         {
             accountBalance=getAccountBalance()-money;
         }
     }
 }


// Checking account: allows withdrawal down to zero (no minimum balance).
class CheckinsAccount extends  Account{

    public CheckinsAccount(int accountNumber, double accountBalance) {
        super(accountNumber, accountBalance);
    }

    @Override
    public void withdraw(double money) {
            if (money <= 0)
            {
                throw new RuntimeException("Withdrawal amount should be more than 0");
            }

            else
            {
                accountBalance=getAccountBalance()-money;
            }
        }
}


