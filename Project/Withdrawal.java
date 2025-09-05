public class Withdrawal implements Transaction {

    private String date ;
    private double amount ;
    private String type ;

    public Withdrawal(String date, double amount, String type) {

        this.date = date ;
        this.amount = amount ;
        this.type = type ;
    
    }

    public void withdraw(double amount) {

        System.out.println("Withdrawn : " + amount);
    
    }

    public void deposit(double amount) {

        System.out.println("Operation not supported in Withdrawal.") ;

    }

    public void transfer(Account toAccount, double amount) {

        System.out.println("Operation not supported in this transaction.") ;

    }

    public void display() {

        System.out.println("[Withdrawal] Date: " + date + ", Amount: " + amount + "\n");
    
    }
}
