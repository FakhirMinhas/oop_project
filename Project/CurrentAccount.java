public class CurrentAccount extends Account{

    private double overdraftLimit ;

    public CurrentAccount(){

        super();
        this.overdraftLimit = 0.0 ;
    
    }

    public CurrentAccount( String accountNumber , double balance , Transaction[] transactions , double overdraftLimit ){

        super(accountNumber , balance , transactions) ;
        this.overdraftLimit = overdraftLimit ;
    
    }

    public double getOverdraftLimit(){ 

        return overdraftLimit ; 

    }

    public void setOverdraftLimit(double overdraftLimit) { 

        this.overdraftLimit = overdraftLimit ; 

    }

    public void deposit(double amount) {
        
        balance = balance + amount ;
    
    }

    public void withdraw(double amount) {
        
        if (balance + overdraftLimit >= amount){ 
            balance = balance - amount ;
        }
        else{
            System.out.println("Overdraft limit exceeded.") ;
        }
    
    }

    public void display() {
        System.out.println("\n\t[CurrentAccount] Number : " + accountNumber + "\n\t Balance : " + balance + "\n\t Overdraft Limit : " + overdraftLimit + "\n") ;

    }


}
