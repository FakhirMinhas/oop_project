public class SavingsAccount extends Account {

    private double interestRate ;

    public SavingsAccount(){
    
        super();
        this.interestRate = 0.0;
    
    }

    public SavingsAccount( String accountNumber , double balance , Transaction[] transactions , double interestRate ){

        super( accountNumber , balance , transactions ) ;
        this.interestRate = interestRate ;
    
    }

    public double getInterestRate(){ 

        return interestRate ; 

    }
    
    public void setInterestRate(double interestRate){ 

        this.interestRate = interestRate ; 

    }

    public double computeInterest(){

        return balance * interestRate / 100;
    
    }

    public void deposit(double amount){
        
        balance = balance + amount;
    
    }

    public void withdraw(double amount){

        if (balance >= amount){ 
            balance = balance - amount ;
        }
        else{
            System.out.println("Insufficient funds.") ;
        }
    
    }

    public void display(){

        System.out.println("\t[SavingsAccount] Number : " + accountNumber + "\n\t Balance : " + balance + "\n\t Interest Rate : " + interestRate + "\n");
    
    }


}