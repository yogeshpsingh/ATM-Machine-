import java.util.Scanner;

public class ATMProject {
    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.checkPin();
    }
}
    class ATM {
        private double balance = 10000;
        private int pin = 1234;

        public void checkPin() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();

            if (enteredPin == pin) {
                menu();
            } else {
                System.out.println("Incorrect PIN. Try again.");
            }
        }

        public void menu() {
            Scanner sc = new Scanner(System.in);
            System.out.println("ATM MENU");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    changePin();
                    break;
                case 5:
                    System.out.println("Thank you for using ATM.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice.");
            }
            menu();
        }

        public void checkBalance() {
            System.out.println("Your balance is: ₹" + balance);
        }

        public void depositMoney() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter amount to deposit: ₹");
            double amount = sc.nextDouble();
            balance += amount;
            System.out.println("Money deposited successfully.");
        }

        public void withdrawMoney() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter amount to withdraw: ₹");
            double amount = sc.nextDouble();

            if (amount <= balance) {
                balance -= amount;
                System.out.println("Please collect your cash.");
            } else {
                System.out.println("Insufficient balance.");
            }
        }

        public void changePin() {
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter new PIN: ");
            pin = sc.nextInt();
            System.out.println("PIN changed successfully.");
        }
    }


