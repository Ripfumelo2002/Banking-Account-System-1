
import java.util.InputMismatchException;
import java.util.Scanner;


public class BankAccount{

private String name;
private int age;
private String accountType;
private double balance = 0;


     public BankAccount(){
   }


    public BankAccount(String name, int age, String accountType, double balance){
        
    if(name==null || name.trim().isEmpty()){
        throw new IllegalArgumentException("Name must not be empty");
    }
    if(age<=0){
        throw new IllegalArgumentException("Age must be positive");
    }
    
    if(accountType==null || accountType.trim().isEmpty()){
    throw new IllegalArgumentException("accountType must not be empty");
    }
    if(balance<0){
        throw new IllegalArgumentException("Balance must not be negative");
    }
    
    
    this.name=name.trim();
    this.age= age;
    this.accountType = accountType.trim();
    this.balance = balance;
    
    }
    
    
    
    
    public void displayDetails(){
        System.out.println("\n===========Account Details==========");
        System.out.println("Name: "+ name);
        System.out.println("Age: "+ age);
        System.out.println("Account Type: "+ accountType);
        System.out.println("Balance: R" + balance);
    }
    public void checkBalance(){
        System.out.println("Current Balance"+ balance);
    }
    
    
    public void deposit(double amount){
        if(amount<=0){
            System.out.println("Invalid ammount");
            return;
        }
        balance += amount;
        System.out.println("Deposit successful");
    }
    
    public void withdraw(double amount){
        if(amount<=0){
            System.out.println("Invalid ammount");
            return;
        }if(amount>balance){
            System.out.println("Insufficient Funds");
            return;
        }
           balance-=amount;
           System.out.println("Withdrawal successful");
        
    }
    
    

	public static void main(String[] args) {
	   Scanner sc = new Scanner(System.in);
	   
	   try{
	       //Read Name
	       System.out.println("Enter your name");
	       String name=sc.nextLine();
	       
	       //Read age
	       System.out.println("Enter age: ");
	       int age = sc.nextInt();
	       sc.nextLine();
	       
	       //Read accountType
	       System.out.println("Enter Your accountType");
	       String accountType = sc.nextLine();
	   
	       //Read balance
	       System.out.println("Enter Opening Balance: ");
	       double balance = sc.nextDouble();
	       
	       //Read savings Account balance
	       System.out.println("Enter the savings account balance: ");
	       double savingsBalance = sc.nextDouble();
	       
	       //Read cheque Account balance
	       System.out.println("Enter the cheque account balance: ");
	       double chequeBalance = sc.nextDouble();
	       
	       BankAccount savings = new BankAccount(name, age, "savings", savingsBalance);
	       BankAccount cheque = new BankAccount(name, age, "cheque", chequeBalance);
	       
	       int accountChoice, menuChoice;
	       
	       
	       do{
	           System.out.println("\n=========ACCOUNT CHOICE========");
	           System.out.println("1. Savings account");
	           System.out.println("2. Cheque account");
	           System.out.println("3. Exit");
	           System.out.println("Choice: ");
	           
	           accountChoice = sc.nextInt();
	           
	           if(accountChoice==3)
	               break;
	           BankAccount selected;
	           
	           if(accountChoice ==1){
	               selected = savings;
	           }else{
	               selected = cheque;
	           }
	           
	           do{
	               System.out.println("\n========BANK MENU=========");
	               System.out.println("1. View Details");
	               System.out.println("2. Check Balance");
	               System.out.println("3. Deposit");
	               System.out.println("4. Withdraw");
	               System.out.println("5. Change Account");
	               
	               System.out.println("Choose: ");
	               menuChoice = sc.nextInt();
	               
	               switch(menuChoice){
	                    case 1 :
	                        selected.displayDetails();
	                        break;
	                        
	                   case 2:
	                       selected.checkBalance();
	                       break;
	                       
	                   case 3:
	                       System.out.println("Enter deposit amount: ");
	                       selected.deposit(sc.nextDouble());
	                       break;
	                       
	                   case 4:
	                       System.out.println("Enter Withdrawal amount: ");
	                       selected.withdraw(sc.nextDouble());
	                       break;
	                       
	                   case 5:
	                       System.out.println("Returning to account section");
	                       break;
	                       
	                   default:
	                       System.out.println("Invalid choice:  ");
	               }
	               }while(menuChoice != 5);
	               
	           }while(accountChoice != 3);
	           System.out.println("\nThank you for using our Banking System");
	       
	       
	  
	   }catch(InputMismatchException e){
	       System.out.println("Error: Age must be a valid integer");
	   }catch(IllegalArgumentException e){
	   System.out.println("Validation Error: " + e.getMessage());
	   }finally{
	       sc.close();
	   }
	}
}

