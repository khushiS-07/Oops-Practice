public class BankManageClass {
    //Properties
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;

    //Constructor
    public BankManageClass(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
    }

    //Getter & Setter
    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    //Working Methods
    public void deposit(double amount){
        if(amount>0){
            balance += amount;
            System.out.println("Deposided amount :" + amount);
        }
        else{
            System.out.println("invalid amount!");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount <= balance){
            balance -= amount;
            System.out.println("Withdraw amount from account : " + amount);
        }
        else{
            System.out.println("Invaild amount!");
        }
    }

    public double checkBalance(){
        return balance;
    }

    public void applyInterest(double rate){
        if(rate>0){
            double intrest = balance * rate /100;
            balance += intrest;
            System.out.println("Intrest Appiled on your Balance : " + intrest);
        }
        else{
            System.out.println("Invaild Intrest Rate! ");
        }
    }




    //toString Method
    @Override
    public String toString() {
        return "BankManageClass{" +
                "accountNumber='" + accountNumber + '\'' +
                ", accountHolderName='" + accountHolderName + '\'' +
                ", balance=" + balance +
                ", accountType='" + accountType + '\'' +
                '}';
    }
}
