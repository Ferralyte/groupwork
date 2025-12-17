public class Bank {

    public Account openAccount(Customer customer, double initialBalance) {
        return new Account(customer, initialBalance);
    }

    public boolean transfer(Account from, Account to, double amount) {
        Transaction tx = new Transaction(from, to, amount);
        tx.execute();
        return tx.isSuccess();
    }

    public void applyTransaction(Transaction tx) {
        tx.execute();
    }
}
