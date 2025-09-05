public class Customer {

    private static int idCounter = 1 ;
    private int customerId ;
    private String name ;
    private String cnic ;
    private String address ;
    private Account account ;
    private LoanManagement loan ;

    public Customer() {

        customerId = idCounter++ ;
        name = "Null" ;
        cnic = "Null" ;
        address = "Null" ;

    }

    public Customer( String name , String cnic , String address , Account account ){

        this.customerId = idCounter++ ;
        this.name = name ;
        this.cnic = cnic ;
        this.address = address ;
        this.account = account ;

    }

    public int getCustomerId(){ 

        return customerId ; 

    }
    
    public String getName(){ 

        return name ; 

    }
    
    public void setName(String name){ 

        this.name = name ; 

    }
    
    public String getCnic(){ 

        return cnic ; 

    }
    
    public void setCnic(String cnic){ 

        this.cnic = cnic ; 

    }
    
    public String getAddress(){ 

        return address ; 

    }
    
    public void setAddress(String address){ 

        this.address = address ; 

    }
    
    public Account getAccount(){ 

        return account ; 

    }

    public void setAccount(Account account){ 

        this.account = account ; 

    }
    
    public void setLoan(LoanManagement loan){ 

        this.loan = loan ; 

    }

    public void display(){

        System.out.println("\tCustomer ID : " + customerId);
        System.out.println("\tName        : " + name);
        System.out.println("\tCNIC        : " + cnic);
        System.out.println("\tAddress     : " + address);
        System.out.println();
        if(loan != null){ 
            loan.display() ;
        }

    }

}
