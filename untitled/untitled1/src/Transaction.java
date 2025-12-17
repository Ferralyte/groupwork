public class Transaction {
    private Account from;
    private Account to;
    private double amount;
    private boolean success;

    public Transaction(Account from, Account to, double amount) {
        this.from = from;
        this.to = to;
        this.amount = amount;
    }

    public void execute() {
        if (from.withdraw(amount)) {
            to.deposit(amount);
            success = true;
        } else {
            success = false;
        }
    }

    public boolean isSuccess() {
        return success;
    }
}
