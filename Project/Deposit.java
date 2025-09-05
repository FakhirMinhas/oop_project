public class Deposit implements Transaction{

    private String date ;
    private double amount ;
    private String type ;

    public Deposit( String date , double amount , String type ){

        this.date = date ;
        this.amount = amount ;
        this.type = type ;
    
    }

    public void deposit(double amount){

        System.out.println("Deposited : " + amount) ;

    }

    public void withdraw(double amount) {

        System.out.println("Operation not supported in Deposit.") ;

    }
    public void transfer(Account toAccount, double amount) {

        System.out.println("Operation not supported in Deposit.") ;

    }

    public void display(){

        System.out.println("\n\t[Deposit] Date : " + date + "\n\t Amount : " + amount + "\n");
    
    }
}
