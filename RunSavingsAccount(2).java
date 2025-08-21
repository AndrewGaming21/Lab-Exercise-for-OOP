package LabExer3;

import java.util.Scanner;

/*AUTHOR: EMRALINO, JOHN ANDREW F.
 * SECTION: BSIT201A
 * CREATED: AUGUST 07, 2025
 * CODE: EXER#OP1
 * DESC: This program is about creating a Lab Exercise a out savings account 
where there will be of use deposit, withdraw methods for the user.
 */

public class RunSavingsAccount {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        SavingsAccount savings = new SavingsAccount();
        boolean checker = true;
        
        //Interest for the amount
        System.out.println("Input your interest rate: ");
        double rate = scanner.nextDouble();
        SavingsAccount.setInterestRate(rate);
        
        //depositing of the amount
        System.out.println("Enter deposit amount: ");
        double amountMoney = scanner.nextDouble();
        savings.deposit(amountMoney);
        SavingsAccount.showBalance(savings);
        System.out.println("");
        
        //while loop
        while(checker != false){
            System.out.println("Press [D] for another deposit  or "
                    + "press [W] for withdrawal or "
                    + "press [E] to Exit");
            String choosePress = scanner.next().toUpperCase();
            
            switch(choosePress) {
            //This program is for another Deposit
            case "D":
            	choosePress.equals("D");
            		 System.out.println("Enter deposit amount: ");
            		 amountMoney = scanner.nextDouble();
            		 savings.deposit(amountMoney);
            		 SavingsAccount.showBalance(savings);
            		 System.out.println("");
            		 break;
            		 
            //This method is for the withdrawal of the amount
            case "W":
            	choosePress.equals("W");
            		SavingsAccount.showBalance(savings);
                    System.out.println("Choose the amount of money for withdrawal: ");
                    amountMoney = scanner.nextDouble();
                    double withdrawnAmount = savings.withdraw(amountMoney);
                    if(withdrawnAmount > 0) {
                    	System.out.println("Withdrawn amount: " + withdrawnAmount);
                    }else {
                        System.out.println("Insufficient balance for withdrawal.");
                    }
                    SavingsAccount.showBalance(savings);
                    System.out.println("");
                    break;
                    
            //This is for the end of the end for the program if the suer decides not to deposit or withdraw
            case "E":
            	choosePress.equals("E");
            		System.out.println("Thank you for your cooperation!");
            		System.out.println("");
            		checker = false;
            		break;
            //In case the user incorrectly type the letter not mentioned in the methods
            default:
            	System.out.println("Invalid choice. Please try again.");
            }
            //This is for the interest
            if (savings.getBalance() > 1000) {
                savings.addInterest(); 
                System.out.println("Interest added to the balance.");
                SavingsAccount.showBalance(savings);
                System.out.println("");
                
            }            	
        }
        scanner.close();
    }
    
}