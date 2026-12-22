package day12;
import java.util.*;
 
public class Banking {

    int balance = 1000;
    int pin = 1234;

    // Check Balance
    void checkBalance() {
        System.out.println("Available Balance : " + balance);
    }

    // Deposit
    void deposit(int amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposited Successfully");
            System.out.println("Current Balance : " + balance);
        } else {
            System.out.println("Invalid Amount");
        }
    }

    // Withdraw
    void withdraw(int amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdraw Successfully");
            System.out.println("Remaining Balance : " + balance);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    // Main Method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Banking obj = new Banking();

        System.out.print("Enter PIN : ");
        int enteredPin = sc.nextInt();

        if (enteredPin == obj.pin) {

            int choice;

            do {
                System.out.println("\n--- BANKING APPLICATION ---");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Exit");

                System.out.print("Enter Your Choice : ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        obj.checkBalance();
                        break;

                    case 2:
                        System.out.print("Enter Deposit Amount : ");
                        int d = sc.nextInt();
                        obj.deposit(d);
                        break;

                    case 3:
                        System.out.print("Enter Withdraw Amount : ");
                        int w = sc.nextInt();
                        obj.withdraw(w);
                        break;

                    case 4:
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while (choice != 4);

        } else {
            System.out.println("Wrong PIN");
        }

        sc.close();
    }
}
