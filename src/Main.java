import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        double balance = 0;
        boolean isRunning = true;
        int choice;

        // get and process users choice
        while (isRunning){
            System.out.println("***************");
            System.out.println("BANKING PROGRAM");
            System.out.println("***************");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("***************");
            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();
            switch(choice){
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRunning = exitMessage();
                default -> isRunning = invalidChoice();
            }
        }




        // showBalance()

        // deposit()

        // withdraw()

        // EXIT MESSAGE

        scanner.close();
    }

    static void showBalance(double balance){
        System.out.println("***************");
        System.out.printf("Balance: %.2f\n", balance);
    }

    static double deposit(){
        double deposit;
        System.out.println("***************");
        System.out.print("Enter deposit amount: ");
        deposit = scanner.nextDouble();
        if(deposit<0){
            System.out.println("***************");
            System.out.println("Deposit amount can't be negative.");
            return 0;
        }else{
            return deposit;
        }
    }

    static double withdraw(double balance){
        double withdraw;
        System.out.println("***************");
        System.out.print("Enter withdraw amount: ");
        withdraw = scanner.nextDouble();
        if(withdraw<0){
            System.out.println("***************");
            System.out.println("Withdraw amount can't be negative.");
            return 0;
        }else if(withdraw>balance){
            System.out.println("***************");
            System.out.println("Not enough funds.");
            return 0;
        }else{
            return withdraw;
        }
    }

    static boolean exitMessage(){
        System.out.println("***************");
        System.out.println("Exiting...");
        System.out.println("***************");
        return false;
    }

    static boolean invalidChoice(){
        System.out.println("***************");
        System.out.println("Invalid Choice");
        return true;
    }
}