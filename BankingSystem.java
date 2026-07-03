import model.BankAccount;
import service.AccountService;
import util.ValidationUtil;

import java.util.Scanner;

public class BankingSystem {

    public static void main(
            String[] args) {

        Scanner sc =
                new Scanner(System.in);

        AccountService service =
                new AccountService();

        int choice;

        do {

            System.out.println(
                    "\n1.Create Account");
            System.out.println(
                    "2.Login");
            System.out.println(
                    "3.Admin");
            System.out.println(
                    "4.Exit");

            choice =
                    sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Account Number : ");

                    String accNo =sc.nextLine();

                    if (!ValidationUtil.isValidAccountNumber(
                                    accNo)) {

                        System.out.println("Account Number must be 6 digits");

                        break;
                    }
                    if (service.findAccount(accNo) != null) {
                        System.out.println("Account Number Already Exists.");
                        break;
                    }

                    System.out.print("Name : ");

                    String name =sc.nextLine();

                    System.out.print("PIN : ");

                    int pin =sc.nextInt();

                    if (!ValidationUtil.isValidPin(pin)) {

                        System.out.println("PIN must be 4 digits");

                        break;
                    }

                    System.out.print("Initial Balance : ");

                    double balance =sc.nextDouble();
                    
                    BankAccount account = new BankAccount(accNo,name,pin,balance);

                    service.addAccount(account);

                    System.out.println("Account Created");

                    break;

                case 2:

    System.out.print("Account Number : ");
    String number = sc.next().trim();

    System.out.print("PIN : ");
    int userPin = sc.nextInt();

    BankAccount current = service.findAccount(number);

    // Account does not exist
    if (current == null) {
        System.out.println("Account Not Found.");
        break;
    }

    // Debug (remove later if you want)
    System.out.println("Entered PIN : " + userPin);
    System.out.println("Stored PIN  : " + current.getPin());

    // Wrong PIN
    if (current.getPin() != userPin) {
        System.out.println("Invalid PIN.");
        break;
    }

    System.out.println("\n Login Successful");
    System.out.println("Welcome " + current.getHolderName());

    int c;

    do {

        System.out.println("\n===== CUSTOMER MENU =====");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Mini Statement");
        System.out.println("5. Set New PIN");
        System.out.println("6. Logout");

        System.out.print("Enter Choice : ");
        c = sc.nextInt();

        try {

            switch (c) {

                case 1:

                    System.out.print("Enter Amount : ");
                    current.deposit(sc.nextDouble());

                    service.save();

                    System.out.println("Deposit Successful.");
                    break;

                case 2:

                    System.out.print("Enter Amount : ");
                    current.withdraw(sc.nextDouble());

                    service.save();

                    System.out.println("Withdrawal Successful.");
                    break;

                case 3:

                    System.out.println("Current Balance : ₹" +
                            current.getBalance());
                    break;

                case 4:

                    current.showMiniStatement();
                    break;
                case 5:
                    System.out.println("Enter Old PIN");
                    int oldPin=sc.nextInt();
                    if(!(oldPin==current.getPin())){
                        System.out.println("Incorrect Old PIN.");
                        break;
                    }
                    System.out.println("Enter New PIN : ");
                    int userNewPin=sc.nextInt();
                    if(!ValidationUtil.isValidPin(userNewPin)){
                        System.out.println("PIN must be in 4 Digits.");
                        break;
                    }
                    current.setPin(userNewPin);
                    service.save();
                    System.out.println("PIN Changed Succeddfully.");
                    break;

                case 6:

                    System.out.println("Logged Out Successfully.");
                    break;

                default:

                    System.out.println("Invalid Choice.");

            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    } while (c != 6);

    break;

                case 3:

                    System.out.println(
                            "\nAll Accounts");

                    for (BankAccount acc :
                            service.getAccounts()) {

                        System.out.println(
                                acc);
                    }

                    System.out.println(
                            "Total Bank Balance : ₹"
                                    +
                                    service
                                            .totalBalance());

                    break;

                case 4:

                    System.out.println(
                            "Thank You");

                    break;

                default:

                    System.out.println(
                            "Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}