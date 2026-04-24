public class Account {
    protected String accountNumber;
    protected double balance;
    public Account(String accountNumber, double balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    public Account(){
        
    }
    public void displayAccountInfo(){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }
     public void setBalance(double balance){
        this.balance = balance;
    }
    
    public String getAccountNumber(){
        return accountNumber;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        balance += amount;
    }
    public void withdraw(double amount){
        if (balance >= amount){
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }
    
    
}
