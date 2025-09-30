public class HDFC implements CentralBank {
    String name, accNO, accType;
    long balance;

    public HDFC(String name, String accNO, String accType, long balance) {
        this.name = name;
        this.accNO = accNO;
        this.accType = accType;
        this.balance = balance;
    }


    @Override
    public long getBalance() {
        return balance;
    }

    @Override
    public void withdraw(long amount) {
        if (balance > amount) {
            balance = balance - amount;
            System.out.printf("Your balance is " + balance);
        } else {
            System.out.println("insufficient balance\n transaction failed");
        }
    }

    @Override
    public void deposit(long amount) {
        balance = balance + amount;
        System.out.println("Your available balance is: " + balance);
    }

    @Override
    public void showAccount() {
        System.out.println("Your name:" + name);
        System.out.println("Your balance:" + balance);
        System.out.println("Your accNO:" + accNO);
        System.out.println("Your accType:" + accType);
    }

    @Override
    public boolean search(String accNO) {
        return false;
    }
}
