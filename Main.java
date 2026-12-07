import java.util.Random;
import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static String holderName = "";
    static String accountNumber = "";
    static boolean accountCreated = false;

    public static void main(String[] args) {

        double balance = 0;
        boolean isRunning = true;
        int choice;

        while(isRunning){
            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***************");
            System.out.println("1. Create Account");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Account Information");
            System.out.println("6. Exit");
            System.out.println("***************");

            System.out.print("Enter your choice (1-6): ");
            choice = scanner.nextInt();

            switch(choice){
                case 1 -> createAccount();
                case 2 -> { if(hasAccount()) showBalance(balance); }
                case 3 -> { if(hasAccount()) balance += deposit(); }
                case 4 -> { if(hasAccount()) balance -= withdraw(balance); }
                case 5 -> { if(hasAccount()) accountInfo(balance); }
                case 6 -> isRunning = false;
                default -> System.out.println("INVALID CHOICE");
            }
        }

        System.out.println("***************************");
        System.out.println("Thank you! Have a nice day!");
        System.out.println("***************************");

        scanner.close();
    }

    static boolean hasAccount(){
        if(!accountCreated){
            System.out.println("Create an account first (option 1)");
        }
        return accountCreated;
    }

    static void createAccount(){

        if(accountCreated){
            System.out.println("Account already exists");
            return;
        }

        scanner.nextLine();  

        System.out.print("Enter account holder name: ");
        holderName = scanner.nextLine();

        accountNumber = "ACC" + (100000 + new Random().nextInt(900000));
        accountCreated = true;

        System.out.println("Account created successfully!");
        System.out.println("Your account number: " + accountNumber);
    }

    static void showBalance(double balance){
        System.out.println("***************");
        System.out.printf("%.2fDH\n", balance);
    }

    static void accountInfo(double balance){
        System.out.println("***************");
        System.out.println("Account number : " + accountNumber);
        System.out.println("Holder name    : " + holderName);
        System.out.printf("Balance : %.2fDH\n", balance);
    }

    static double deposit(){

        double amount;

        System.out.print("Enter an amount to be deposited: ");
        amount = scanner.nextDouble();

        if(amount <= 0){
            System.out.println("Amount must be greater than 0");
            return 0;
        }
        else{
            System.out.println("Deposit successful!");
            return amount;
        }
    }

    static double withdraw(double balance){

        double amount;

        System.out.print("Enter amount to be withdrawn: ");
        amount = scanner.nextDouble();

        if(amount > balance){
            System.out.println("INSUFFICIENT FUNDS");
            return 0;
        }
        else if(amount <= 0){
            System.out.println("Amount must be greater than 0");
            return 0;
        }
        else{
            System.out.println("Withdrawal successful!");
            return amount;
        }
    }
}