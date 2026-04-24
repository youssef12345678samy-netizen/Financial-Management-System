public class CurrentAccount extends Account {
    private double overdraftlimit;
    public CurrentAccount(String accountNumber, double balance, double overdraftlimit){
        super(accountNumber, balance);
        this.overdraftlimit = overdraftlimit;
    }
    @Override
    public void displayAccountInfo(){
        super.displayAccountInfo();
        System.out.println("Overdraft Limit: " + overdraftlimit);
    }
    public double getOverdraftlimit() {
        return overdraftlimit;
    }
    public void setOverdraftlimit(double overdraftlimit) {
        this.overdraftlimit = overdraftlimit;
    }
    public void withdraw(double amount) {
        if (balance + overdraftlimit >= amount) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds, including overdraft limit");
        }
    }
    

}
