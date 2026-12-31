/*

The goal is to show this menu until the user exits:
1. Check balance
2. Deposit
3. Withdraw
4. Exit
Choose:

Requirements

Start with a balance of 100.00. If you've already built BankAccount, use an object of that instead.
Keep the menu going with a while or do-while loop.
Handle the choice with a switch, including a default for something like 9.
Write a readAmount method that asks for an amount and returns a double.
If the user types abc, catch the exception, print a message and show the menu again.
Throw an exception for amounts of 0 or less, and for withdrawing more than the balance. Catch both and print their messages.
Print money with two decimals.
 */
import java.util.Scanner;
public class ATM {

    //takes in the input for the amount of money the user wants to deposit and then converts it to a double
    public static double readAmount(Scanner input){
        String amount = input.nextLine();//read the input from the user
        double money = Double.parseDouble(amount);//convert it to a double
        return money;
    }

    //the atm function
    public static void runAtm(){
        //create variable for the starting money-- $100
        double balance = 100.00;
        //now enter the loop for the atm options until the user exits
        Scanner ip = new Scanner(System.in); //scanner for the whole program
        int choice = 0;//for the number the user chooses
        do{
            System.out.println("Please choose from the following options: ");
            System.out.println("Enter 1-4: \n1. Check balance\n2. Deposit\n3. Withdraw\n4. Exit");
            try{
                choice = Integer.parseInt(ip.nextLine());
                switch(choice){
                    case 1:
                        System.out.println("Balance: " + balance);
                        break;

                    case 2:
                        System.out.println("Enter how much you would like to deposit: ");
                        double money = readAmount(ip);
                        balance += money;
                        System.out.println("Your new balance: " + balance);
                        break;

                    case 3:
                        System.out.println("Please enter the amount you would like to withdraw: ");
                        double withdraw = readAmount(ip);
                        if(withdraw <= 0 || withdraw > balance){
                            System.out.println("Not valid amount");
                            throw new Exception("Not valid");
                        }
                        balance -= withdraw;
                        System.out.println("New balance: " + balance);
                        break;

                    case 4:
                        System.out.println("Have a great day");
                        break;
                    default:
                        System.out.println("Invalid choice");
                        break;
                }
            }
            catch(Exception e){
                e.getMessage();
            }

        }while(choice != 4);
    }

    public static void main(String[] args){
        runAtm();
    }
}
