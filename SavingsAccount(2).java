
package LabExer3;

/* This class is all about the declaration that will be used in the main class
for the savings account of a user.
 */

public class SavingsAccount {
    private double balance;
    public static double interestRate = 0;

// This method is the declaration for the balance value set to 0.    
public SavingsAccount(){
       this.balance = 0;
}
//Setter for the interest rate
public static void setInterestRate(double newRate){
    interestRate = newRate;
}
//getter for the interest Rate
public static double getInterestRate(){
    return interestRate;
}
//getter for the balance
public double getBalance(){
    return balance;
}
//this is for the deposit of the amount
public void deposit(double amount){
    balance += amount;
}
//this for the withdrawal of the amount
public double withdraw(double amount){
       if(balance >= balance) {
    	   balance -= amount;
    	   return amount;
       }else {
    	   return 0;
       }
}
// This for the the balance with the interest
public void addInterest(){
    double interest = balance * interestRate;
    balance += interest;
    
}

public static void showBalance(SavingsAccount account){
    System.out.println("Current Balance Savings: " + account.getBalance());
}

}


