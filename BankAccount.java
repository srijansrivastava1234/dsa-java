
public class BankAccount {

    private int balance;
    private static int totalAccounts = 0;

    BankAccount(int initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance needs to be Positive");
        }
        this.balance = initialBalance;
        totalAccounts++;
    }

    public void deposit(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("deposit can not be negative");
        } else {
            this.balance += amount;
        }
    }

    public int getBalance() {
        return this.balance;
    }

    public static int getTotalAccounts() {
        return totalAccounts;
    }

    public static void main(String[] args) {
        BankAccount a = new BankAccount(100);
        BankAccount b = new BankAccount(50);
        a.deposit(40);

        System.out.println(a.getBalance());
        System.out.println(b.getBalance());
        System.out.println(BankAccount.getTotalAccounts());

        try {
            a.deposit(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        String s1 = new String("java");
        String s2 = new String("java");
        System.out.println(s1==s2);
        System.out.println(s1.equals(s2));
    }
}
