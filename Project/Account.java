public abstract class Account {

    protected String accountNumber;
    protected double balance;
    protected Transaction[] transactions;
    protected int transactionCount;

    public Account(){

        this.accountNumber = "Null" ;
        this.balance = 0.0 ;
        this.transactions = new Transaction[100] ;
        this.transactionCount = 0 ;
    
    }

    public Account( String accountNumber , double balance , Transaction[] transactions ){
    
        this.accountNumber = accountNumber ;
        this.balance = balance ;
        this.transactions = transactions ;
        this.transactionCount = 0 ;
    
    }

    public String getAccountNumber(){
        
        return accountNumber; 
    
    }
    
    public void setAccountNumber(String accountNumber){ 
    
        this.accountNumber = accountNumber ; 
    
    }

    public double getBalance(){ 

        return balance ; 

    }
    
    public void setBalance(double balance){ 

        this.balance = balance ; 

    }

    public Transaction[] getTransaction(){ 

        return transactions ; 

    }

    public void addTransaction(Transaction t){

        if (transactionCount < transactions.length){
            transactions[transactionCount++] = t;
        }
    
    }

    public abstract void deposit(double amount) ;
    public abstract void withdraw(double amount) ;
    public abstract void display() ; 

}