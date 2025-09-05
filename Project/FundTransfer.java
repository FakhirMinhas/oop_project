class FundTransfer implements Transaction {

    private Account sender ;
    private Account receiver ;
    private double amount ;

    public FundTransfer( Account sender , Account receiver , double amount ){

        this.sender = sender ;
        this.receiver = receiver ;
        this.amount = amount ;

    }

    public Account getSender(){

        return sender ; 

    }
    
    public void setSender(Account sender){ 

        this.sender = sender ; 

    }
    
    public Account getReceiver() { 

        return receiver ; 

    }
    
    public void setReceiver(Account receiver){ 

        this.receiver = receiver ; 

    }
    
    public double getAmount() { 

        return amount ; 

    }
    
    public void setAmount(double amount){ 

        this.amount = amount ; 

    }

    public void transfer( Account toAccount , double amount ){

        if (sender.getBalance() >= amount) {

            sender.withdraw(amount) ;
            toAccount.deposit(amount) ;
            System.out.println("Transfer successful.") ;
        
        } 
        else {
            System.out.println("Transfer failed. Insufficient funds.") ;
        }
    
    }

    public void deposit(double amount) {

        System.out.println("Operation not supported in FundTransfer.") ;

    }
    public void withdraw(double amount) {

        System.out.println("Operation not supported in FundTransfer.") ;

    }

    public void display() {

        System.out.println("\t[FundTransfer] From : " + sender.getAccountNumber() + "\n\t To : " + receiver.getAccountNumber() + "\n\t Amount : " + amount + "\n") ;
    
    }


}
