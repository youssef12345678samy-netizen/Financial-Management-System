public class Main {
    public static void main(String[] args) {
        SavingsAccount S1 = new SavingsAccount("SA123", 1000.0, 5.0);   
        CurrentAccount C1 = new CurrentAccount("CA456", 500.0, 200.0);
        S1.displayAccountInfo();
        S1.deposit(200.0);
        S1.displayAccountInfo();
        System.out.println("################################################");
        C1.displayAccountInfo();
        C1.withdraw(600.0);
        C1.displayAccountInfo();    
    }
}
 
