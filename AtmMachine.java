import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.ArrayList;

public class AtmMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        try {
            int PIN;
            double amount = 0.0;
            System.out.print("Enter a PIN to Generate Your ATM PIN: ");
            // ******int userPIN = input.nextInt();
            AtmWorking atm = new AtmWorking(input.nextInt());
            // input.nextLine(); // ****Can create an error
            while (true) {
                int userchoice = atmMenu(input);
                if (userchoice == 1 || userchoice == 2 || userchoice == 3 || userchoice == 4 || userchoice == 5) {
                    PIN = askPinFromUser(input);
                    if (!atm.validPin(PIN)) {
                        System.out.println("INVALID PIN. Try again with Valid PIN.");
                        continue;
                    }
                }
                switch (userchoice) {
                    case 1:
                        System.out.println("Available Balance : " + atm.balanceInquiry());
                        break;
                    case 2:
                        System.out.print("Please Enter The Withdrawal Amount In Multiples Of Rs 100 : ");
                        amount = input.nextDouble();
                        atm.cashWithdrawal(amount);
                        break;
                    case 3:
                        System.out.print("Enter Deposit Amount: ");
                        amount = input.nextDouble();
                        atm.cashDeposit(amount);
                        break;
                    case 4:
                        System.out.print("Enter Your New ATM PIN: ");
                        PIN = input.nextInt();
                        atm.pinChange(PIN);
                        break;
                    case 5:
                        atm.transactionHistory();
                        break;
                    case 6:
                        System.out.println("------THANK YOU!-----");
                        System.out.println("For Visiting Our ATM.");
                        System.out.println();
                        return;
                    default:
                        System.out.println("Invalid Input! Please try again with valid option no.");
                }
            }

        } catch (InputMismatchException e) {
            System.out.println(e.getMessage());
        } finally {
            input.close();
        }

    }

    public static int atmMenu(Scanner input) {
        System.out.println();
        System.out.println("-----------------Welcome to ATM-----------------");
        System.out.println("1. Balance Inquiry.");
        System.out.println("2. Cash Withdrawal.");
        System.out.println("3. Cash Deposit.");
        System.out.println("4. PIN Change.");
        System.out.println("5. Transaction History.");
        System.out.println("6. EXIT");
        System.out.print("Please select an Option (Between 1-6): ");
        int choice = input.nextInt();
        input.nextLine();
        return choice;
    }

    public static int askPinFromUser(Scanner input) {
        System.out.print("Enter Your ATM PIN For Performing Choosen Option : ");
        int PIN = input.nextInt();
        // input.nextLine();
        return PIN;
    }
}


class AtmWorking {

    private double balance = 0;
    private int PIN;
    ArrayList<Double> transhistory = new ArrayList<>();

    public AtmWorking(){
        this.PIN = 0000;
    }

    public AtmWorking(int PIN){
        this.PIN = PIN;
    }

    public boolean validPin(int PIN){
        if(this.PIN==PIN){
            return true;
        }else{
            return false;
        }
    }

    public double balanceInquiry(){
        return balance;
    }

    public void cashWithdrawal(double amount){
        if(1<=amount && amount<=balance){
            balance -= amount;
            transhistory.add(-amount);
            System.out.println("Rs." +amount+ " Debited Successfully!");
        }
        else if(amount>=balance){
            System.out.println("Operation failed due to Insufficient Balance!");
        }
        else{
            System.out.println("INVALID AMOUNT! Try again with a valid amount.");
        }
    }

    public void cashDeposit(double amount){
        balance += amount;
        transhistory.add(amount);
        System.out.println("Rs." +amount+ " Credited Successfully!");
    }

    public void pinChange(int PIN){
        this.PIN = PIN;
        System.out.println("Your ATM PIN has been changed Successfully!");
    }

    public void transactionHistory(){
        if(transhistory.size()==0){
            System.out.println("No Transactions Performed Yet To Show.");
        }
        else{
            for(int i = transhistory.size()-1; i>=0; i--){
                if(transhistory.get(i)<0){
                    System.out.println(transhistory.size()-i + ". Rs." + (-transhistory.get(i)) + " Amount debited from your acc.");
                }else{
                    System.out.println(transhistory.size()-i + ". Rs." + transhistory.get(i) + " Amount Credited in your acc.");
                }
            }
        }
    }
}
