import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Scanner;

public class BankDriver {

    public static CentralBank createAccount(ArrayList<CentralBank> C) {
        int choice;
        String name, accNo, accType;
        long balance;
        boolean found;

        CentralBank cus1 = null;
        Scanner input = new Scanner(System.in);
        System.out.println("enter your bank:");
        System.out.println("1.HDFC");
        System.out.println("2.sbi");
        System.out.println("3.bank of baroda");
        choice = input.nextInt();

        System.out.print("enter name: ");
        name = input.next();
        System.out.print("enter the account no.: ");
        accNo = input.next();
        System.out.print("enter account type: ");
        accType = input.next();
        System.out.println("enter balance: ");
        balance = input.nextLong();

        found = false;
        for (int i = 0; i < C.size(); i++) {
            found = C.get(i).search(accNo);
            if (found) {
                System.out.println("your account no. already exists");
            }
        }
        if (!found) {
            switch (choice) {
                case 1:
                    if (balance < 1000) {
                        System.out.println("Minimum balance is 1000. Please make sure your is 1000");
                    } else {
                        cus1 = new HDFC(name, accNo, accType, balance);
                        System.out.println("Account created");
                        return cus1;
                    }
                    break;
                case 2:
                    if (balance < 2000) {
                        System.out.println("Minimum balance is 2000. Please make sure your is 20000");
                    } else {
                        cus1 = new SBI(name, accNo, accType, balance);
                        System.out.println("Account created in SBI");
                        return cus1;
                    }
                    break;
                case 3:
                    if (balance < 3000) {
                        System.out.println("Minimum balance is 3000. Please make sure your 5000");
                    } else {
                        cus1 = new BankOfBaroda(name, accNo, accType, balance);
                        System.out.println("Account created in BankOfBaroda");
                        return cus1;
                    }
                    break;

                default:
                    System.out.println("wrong Choice");
            }
        }
        return null;
    }

    public static void main(String[] args) {
        ArrayList<CentralBank> bankAccounts = new ArrayList<>();
        CentralBank newAccount = createAccount(bankAccounts);

        if (newAccount != null) {
            bankAccounts.add(newAccount);
            System.out.println("Account successfully added to the system.");
        } else {
            System.out.println("Account creation failed. Please try again.");
        }
    }


}

            
        
    


    

