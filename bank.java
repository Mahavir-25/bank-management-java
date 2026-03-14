
import java.util.ArrayList;
import java.util.Scanner;
class bankaccount {

    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private boolean isActive;

    bankaccount(String accountNumber, String AccountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = AccountHolderName;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = false;

    }

    String getAccountNumber() {
        return this.accountNumber;
    }

    String getaccountHolderName() {
        return this.accountHolderName;

    }

    double getbalance() {
        return this.balance;
    }

    String getaccountType() {
        return this.accountType;
    }
    String setAccountHolderName(String accountholdername){
        this.accountHolderName=accountholdername;
        String msg="The Account Holder Name Updated Successfully";
        return msg;
    }
    String setAccounttype(String accounttype){
        this.accountType=accounttype;
        String msg="The Account Type  Updated Successfully";
        return msg;
    }
    String Deposit(Double amount){
        if(amount>=0){
            this.balance+=amount;
            return "The Amount Deposit Successfully";
            
        }
        
        return "enter the valid amount"; 
    }

    String Widraw(Double amount){
        if(amount<=this.balance){
            this.balance-=amount;
            return "The amount Widraw Successfully";
        }
        return "enter the valid amount";
    }

}

public class bank {
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<bankaccount> accounts=new ArrayList<>();
        System.out.println("====================WELCOME TO OUR BANK====================");


        while (true) {
            System.out.println("+------------------------------------------------------+");
            System.out.println("|  ");
            System.out.println("|  1 CREATE AN ACCOUNT ");
            System.out.println("|  2 VIEW ACCOUNT DETAILS ");
            System.out.println("|  3 EDIT DETAILS");
            System.out.println("|  4 Deposit Amount ");
            System.out.println("|  5 Withdrow Amount ");
            System.out.println("|  6 EXIT");
            System.out.println("|  ");             
            System.out.println("+------------------------------------------------------+");

            int choice = sc.nextInt();
            switch (choice) {
                case 1 -> {
                    System.out.println("+---------------------------------------------------+");
                    System.out.println("Enter your Full Details bellow :");
                    sc.nextLine();  
                    System.out.println("Enter Account Number:");
                    String AccountNumber = sc.nextLine();
                    
                    System.out.println("Enter your Full Name :");
                    String AccountHolderName = sc.nextLine();
                    
                    System.out.println("Enter your Balance :");
                    double balance = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("Enter Account Type:");

                    String accountType = sc.nextLine();
                    System.out.println("+---------------------------------------------------+");
                    System.out.println("|  ACCOUNT CREATED SUCCESSFULLY");
                    System.out.println("+---------------------------------------------------+");
                    
                    accounts.add(new bankaccount(AccountNumber, AccountHolderName, balance, accountType));
                }
                case 2 -> {
                    System.out.println("Enter the Account Number");
                    sc.nextLine();
                    String searchAcc=sc.nextLine();
                    boolean found=false;
                    for(bankaccount acc :accounts){
                        if(acc.getAccountNumber().equals(searchAcc)){
                            System.out.println("+------------------------------------------------------+");
                            System.out.println("|  ");
                            System.out.println("|  Account Number:"+acc.getAccountNumber());
                            System.out.println("|  Account Holder Name:"+acc.getaccountHolderName());
                            System.out.println("|  Account Balance:"+acc.getbalance());
                            System.out.println("|  Account Type"+acc.getaccountType());
                            System.out.println("|  ");
                            System.out.println("|  ");
                            System.out.println("+------------------------------------------------------+");
                            found=true;

                        }
                    
                    }
                    if(!found){
                        System.out.println("Account Does Not Exist");
                    }
                }
                case 3 -> {
                    System.out.println("");
                    System.out.println("");
                    System.out.println("Choose detail Witch details you wants to Update");
                    System.out.println("1 ACCOUNT HOLDER NAME");
                    System.out.println("2 ACCOUNT TYPE");
                    int choose =sc.nextInt();
                    System.out.println("Enter The Account Number:");
                    sc.nextLine();
                    String searchacc=sc.nextLine();
                    boolean find=false;
                    boolean found;
                    String searchAcc;
                    switch(choose){
                        case 1 -> {
                            for(bankaccount acc :accounts){
                                if(acc.getAccountNumber().equals(searchacc)){
                                    System.out.println("+-----------------------------------------------+");
                                    System.out.println("");
                                    System.out.println("Enter The Account Holder Name:");
                                    String accountholdername=sc.nextLine();
                                    System.out.println(acc.setAccountHolderName(accountholdername));
                                    System.out.println("");
                                    System.out.println("");
                                    System.out.println("+-----------------------------------------------+");
                                    find=true;

                                }
                            
                            }
                            if(!find){
                                System.out.println("Account Does Not Exist");
                            }
                            break;
                        }
                        
                        case 2 -> {
                            for(bankaccount acc :accounts){
                                if(acc.getAccountNumber().equals(searchacc)){
                                    System.out.println("+------------------------------------------------+");
                                    System.out.println("");
                                    System.out.println("Enter The Account type:");
                                    String accounttype=sc.nextLine();
                                    System.out.println(acc.setAccounttype(accounttype));
                                    System.out.println("");
                                    System.out.println("");
                                    System.out.println("+-------------------------------------------------+");
                                    find=true;

                                }
                            
                            }
                            if(!find){
                                System.out.println("Account Does Not Exist");
                            }
                            
                            break;
                        }
                        default -> {
                            System.out.println("enter the valid option ");
                        }
                    }
                }
                case 4 -> {
                    
                    System.out.println("Enter the Account Number ");
                    sc.nextLine();
                    String searchAcc=sc.nextLine();
                    boolean found =false;
                    for(bankaccount acc:accounts){
                        if(acc.getAccountNumber().equals(searchAcc)){
                            System.out.println("Enter the Value To Deposit:");
                            Double amount=sc.nextDouble();
                            System.out.println(acc.Deposit(amount));
                            

                            
                        }
                    }
                    break;
                }
                        
                case 5 -> {
                    System.out.println("Enter the Account Number ");
                    sc.nextLine();
                    String searchAcc=sc.nextLine();
                    Boolean found =false;
                    for(bankaccount acc:accounts){
                        if(acc.getAccountNumber().equals(searchAcc)){
                            System.out.println("Enter the Value To widraw:");
                            Double amount=sc.nextDouble();
                            System.out.println(acc.Widraw(amount));
                            found=true;
                            
                            
                        }
                    }
                    break;
                }
                default-> {
                    System.out.println("Log Out Successfully!!!!!!!!!!!!!!!!!!");
                    break;
                }
                        
                        
                        
                        
                        
                        
                        
                    }   }

        

    }
}


