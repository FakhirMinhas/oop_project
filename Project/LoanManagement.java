public class LoanManagement {

    private double loanAmount ;
    private double interestRate ;
    private String dueDate ;

    public LoanManagement(){
    
        loanAmount = 0.0 ;
        interestRate = 0.0 ;
        dueDate = "Null" ;
    
    }

    public LoanManagement( double loanAmount , double interestRate , String dueDate ){

        this.loanAmount = loanAmount ;
        this.interestRate = interestRate ;
        this.dueDate = dueDate ;
    
    }

    public double getLoanAmount(){ 

        return loanAmount ; 

    }
    
    public void setLoanAmount(double loanAmount){ 

        this.loanAmount = loanAmount ; 

    }
    
    public double getInterestRate(){ 

        return interestRate ; 

    }
    
    public void setInterestRate(double interestRate){ 

        this.interestRate = interestRate ; 

    }
    
    public String getDueDate(){ 

        return dueDate ; 

    }
    
    public void setDueDate(String dueDate){ 

        this.dueDate = dueDate ; 

    }

    public void applyLoan(){

        System.out.println("Loan of " + loanAmount + " at " + interestRate + "% interest approved until " + dueDate);

    }

    public void repayLoan(){
        
        System.out.println("Loan repaid.");
    
    }

    public void display() {
    
        System.out.println("Loan Amount: " + loanAmount + ", Interest: " + interestRate + "%, Due Date: " + dueDate);
    
    }

}
