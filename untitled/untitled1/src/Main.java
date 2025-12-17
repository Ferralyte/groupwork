public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();
        Customer customer = new Customer("Ivan");

        Account account1 = bank.openAccount(customer, 1000);
        Account account2 = bank.openAccount(customer, 2000);

        boolean success1 = bank.transfer(account1, account2, 300);
        System.out.println(success1);
        System.out.println(account1.getBalance());
        System.out.println(account2.getBalance());

        boolean success2 = bank.transfer(account2, account1, 1000);
        System.out.println(success2);
        System.out.println(account1.getBalance());
        System.out.println(account2.getBalance());
    }
}
