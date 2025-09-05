import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Bank bank = new Bank();

        Transaction[] transactions1 = new Transaction[100];
        Transaction[] transactions2 = new Transaction[100];
        Transaction[] transactions3 = new Transaction[100];
        Transaction[] transactions4 = new Transaction[100];

        Account acc1 = new SavingsAccount("SA1001", 5000.0, transactions1, 4.5);
        Account acc2 = new CurrentAccount("CA1002", 3000.0, transactions2, 1000.0);
        Account acc3 = new SavingsAccount("SA1003", 8000.0, transactions3, 5.0);
        Account acc4 = new CurrentAccount("CA1004", 1500.0, transactions4, 500.0);

        Customer cust1 = new Customer("Ali Khan", "12345-6789012-3", "Lahore", acc1);
        Customer cust2 = new Customer("Sara Malik", "98765-4321098-7", "Karachi", acc2);
        Customer cust3 = new Customer("Usman Raza", "24680-1357924-6", "Islamabad", acc3);
        Customer cust4 = new Customer("Ayesha Noor", "13579-2468013-9", "Peshawar", acc4);

        bank.addCustomer(cust1);
        bank.addCustomer(cust2);
        bank.addCustomer(cust3);
        bank.addCustomer(cust4);

        int choice = 0;
        while (choice != 7) {
            System.out.println("\n\t========= Bank Menu =========");
            System.out.println();
            System.out.println("\t1. Add New Customer");
            System.out.println("\t2. Fund Transfer");
            System.out.println("\t3. Withdraw Money");
            System.out.println("\t4. Deposit Money");
            System.out.println("\t5. Apply for Loan");
            System.out.println("\t6. Display All Customers");
            System.out.println("\t7. Exit");
            System.out.println();
            System.out.print("\tEnter your choice: ");
            choice = input.nextInt();
            input.nextLine();

            if (choice == 1) {
                System.out.print("\tEnter customer name : ");
                String name = input.nextLine();
                System.out.print("\tEnter CNIC          : ");
                String cnic = input.nextLine();
                System.out.print("\tEnter address       : ");
                String address = input.nextLine();
                System.out.print("\tEnter account type (1 = Savings, 2 = Current) : ");
                int accType = input.nextInt();
                input.nextLine();
                System.out.print("\tEnter account number  : ");
                String accNum = input.nextLine();
                System.out.print("\tEnter opening balance : ");
                double balance = input.nextDouble();
                input.nextLine();

                Account acc = null;
                if (accType == 1) {
                    System.out.print("\tEnter interest rate: ");
                    double rate = input.nextDouble();
                    acc = new SavingsAccount(accNum, balance, new Transaction[100], rate);
                } else if (accType == 2) {
                    System.out.print("\tEnter overdraft limit: ");
                    double limit = input.nextDouble();
                    acc = new CurrentAccount(accNum, balance, new Transaction[100], limit);
                } else {
                    System.out.println("\tInvalid account type.");
                    continue;
                }

                Customer newCustomer = new Customer(name, cnic, address, acc);
                bank.addCustomer(newCustomer);
                System.out.println("\tCustomer added successfully.");
            }

            else if (choice == 2) {
                System.out.print("\tEnter sender ID: ");
                int sid = input.nextInt();
                System.out.print("\tEnter receiver ID: ");
                int rid = input.nextInt();
                System.out.print("\tEnter transfer amount: ");
                double amount = input.nextDouble();

                Customer sender = bank.getCustomerById(sid);
                Customer receiver = bank.getCustomerById(rid);

                if (sender != null && receiver != null) {
                    FundTransfer ft = new FundTransfer(sender.getAccount(), receiver.getAccount(), amount);
                    ft.transfer(receiver.getAccount(), amount);
                    sender.getAccount().addTransaction(ft);
                    receiver.getAccount().addTransaction(ft);
                    ft.display();

                    System.out.println("\n---- Updated Account Balances ----");
                    System.out.println("Sender (" + sender.getName() + ") Balance: " + sender.getAccount().getBalance());
                    System.out.println("Receiver (" + receiver.getName() + ") Balance: " + receiver.getAccount().getBalance());
                } else {
                    System.out.println("Invalid sender or receiver ID.");
                }
            }

            else if (choice == 3) {
                System.out.print("Enter customer ID: ");
                int cid = input.nextInt();
                System.out.print("Enter amount to withdraw: ");
                double amount = input.nextDouble();
                input.nextLine();

                Customer c = bank.getCustomerById(cid);
                if (c != null) {
                    c.getAccount().withdraw(amount);
                    Transaction tr = new Withdrawal(new Date().toString(), amount, "Withdrawal");
                    c.getAccount().addTransaction(tr);
                    tr.withdraw(amount);
                    tr.display();

                    System.out.println("\nUpdated Balance: " + c.getAccount().getBalance());
                } else {
                    System.out.println("Customer not found.");
                }
            }

            else if (choice == 4) {
                System.out.print("Enter customer ID: ");
                int cid = input.nextInt();
                System.out.print("Enter amount to deposit: ");
                double amount = input.nextDouble();
                input.nextLine();

                Customer c = bank.getCustomerById(cid);
                if (c != null) {
                    c.getAccount().deposit(amount);
                    Transaction tr = new Deposit(new Date().toString(), amount, "Deposit");
                    c.getAccount().addTransaction(tr);
                    tr.deposit(amount);
                    tr.display();

                    System.out.println("\nUpdated Balance: " + c.getAccount().getBalance());
                } else {
                    System.out.println("Customer not found.");
                }
            }

            else if (choice == 5) {
                System.out.print("Enter account number to apply loan: ");
                String accNum = input.nextLine();
                Customer matched = bank.getCustomerByAccount(accNum);

                if (matched != null) {
                    System.out.print("Enter loan amount: ");
                    double loanAmount = input.nextDouble();
                    input.nextLine();
                    System.out.print("Enter due date: ");
                    String dueDate = input.nextLine();
                    LoanManagement loan = new LoanManagement(loanAmount, 12.0, dueDate);
                    matched.setLoan(loan);
                    loan.applyLoan();
                } else {
                    System.out.println("Account number not found.");
                }
            }

            else if (choice == 6) {
                bank.display();
            }

            else if (choice == 7) {
                System.out.println("Goodbye!");
            }

            else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
