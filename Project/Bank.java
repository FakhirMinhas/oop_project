public class Bank {

    private Customer[] customers ;
    private int customerCount ;

    public Bank(){

        customers = new Customer[100] ;
        customerCount = 0 ;
    
    }

    public void addCustomer(Customer customer){

        if(customerCount < customers.length) {
            customers[customerCount++] = customer ;
        }

    }

    public Customer getCustomerById(int id){

        for (int i = 0; i < customerCount; i++) {

            if (customers[i] != null && customers[i].getCustomerId() == id){ 
                return customers[i] ;
            }

        }

        return null ;

    }

    public Customer getCustomerByAccount(String accNum){

        for (int i = 0; i < customerCount; i++) {
        
            if (customers[i] != null && customers[i].getAccount().getAccountNumber().equals(accNum)){
                return customers[i] ;
            }

        }

        return null;
    }

    public void display(){
        System.out.println("\n\t=== Bank Customers ===\n");
        for (int i = 0; i < customerCount; i++) {
            
            if (customers[i] != null){ 
                customers[i].display() ;
            }

        }
    }
}
