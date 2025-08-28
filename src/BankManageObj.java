import java.util.Scanner;

public class BankManageObj {
    public static void main(String[] args) {
        Scanner acc = new Scanner(System.in);

        System.out.print("Enter your Account Number : ");
        String accNo = acc.nextLine();

        System.out.print("Enter Account Holder Name : ");
        String name = acc.nextLine();

        System.out.print("Enter balance of your account");
        double balance = acc.nextDouble();
        acc.nextLine();

        System.out.print("Account Type( Saving / Current : ");
        String type = acc.nextLine();

        // object for class
        BankManageClass bank = new BankManageClass(accNo, name, balance, type);

        // Display account summary
        System.out.println("\n Account Created Successfully!");
        System.out.println(bank);

        System.out.print("Enter Amount you want to deposite :");
        double depoAmt = acc.nextDouble();
        bank.deposit(depoAmt);

        System.out.print("Enter Amount you want to withdraw : ");
        double withAmt = acc.nextDouble();
        bank.withdraw(withAmt);

        System.out.println("\nFinal Account Details:");
        System.out.println(bank);

        System.out.print("Enter Rate  : ");
        double rate = acc.nextDouble();
        bank.applyInterest(rate);

        System.out.println(bank.checkBalance());



    }
}
