import java.util.*;
class BankAccount{
        private String AccountHolderName;
    private int AccountNumber;
    private double balance;
    
    public BankAccount( String Name,int Number){
        this.AccountHolderName=Name;
        this.AccountNumber=Number;
        this.balance=0.0;}
        
        
        public void deposite(double deposite_amt){
            if(deposite_amt>0){
                System.out.println("amount sucessfully deposited");
                balance=balance+deposite_amt;
            }
            else{
                System.out.println("depositioncant be made amount should be valid");
            }
            
            
        }
         public void withdraw(double  withdraw_amt){
             if(withdraw_amt<=balance && withdraw_amt>0){
                 System.out.println("the amount withdrawed succesfully amt:"+withdraw_amt);
                 balance=balance-withdraw_amt;
             }
             else{
                 System.out.println("amt cant be withdrawed");
             }
            
        }
         public void showbalance(){
             System.out.println("the balance amt available is:"+balance);
            
        }
    }

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("welcome");
        System.out.println("enter holdername:");
        String Name=sc.nextLine();
        System.out.println("enter accountName:");
         int Number=sc.nextInt();
         BankAccount acc=new BankAccount(Name,Number);
         int choice;
         do{
             System.out.println("-------------------");
             System.out.println("1.Deposite money:");
             System.out.println("2.Withdraw money:");
             System.out.println("3.check Balance:");
             choice=sc.nextInt();
             switch(choice){
                 case 1:
                     System.out.println("Deposite Money:");
                     double deposite_amt=sc.nextDouble();
                     acc.deposite(deposite_amt);
                     break;
                     
                     
                 case 2:
                     System.out.println("Withdraw Money:");
                     double withdraw_amt=sc.nextDouble();
                     acc.withdraw(withdraw_amt);
                     break;
                     
                 case 3:
                     System.out.println("the balance :");
                     acc.showbalance();
                     break;
                    
                    
                case 4:
                    System.out.println("Thank you for using the Bank System!");
                    break;

                     
             }
             
             
         }while(choice!=4);
         
       
    }
}
