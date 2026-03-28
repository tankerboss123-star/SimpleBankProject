import java.util.Scanner;

public class Program {
    Scanner s = new Scanner(System.in);

    public void start() {
        boolean isActive = true;
        int choice;
        double balance = 0.00;

        while (isActive) {

            System.out.println("Enter a choice of 1-4");
            System.out.println("**************************");
            System.out.println("1. Display funds in your Bank");
            System.out.println("****************************");
            System.out.println("2. Deposit money of your choice: ");
            System.out.println("*********************************");
            System.out.println("3. Withdraw funds");
            System.out.println("********************");
            System.out.println("4. Exit the program");
            System.out.println("********************");


            choice = s.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += depositMoney();
                case 3 -> balance -= withdraw(balance);
                case 4 -> {
                    isActive = false;
                    System.out.println("See you next time :)"); // Deaktiverer while-løkken så programmet avsluttes.
                }

            }
        }


        s.close();
    }
    // Viser saldo på konto.
    public void showBalance(double balance) {
        System.out.printf("kr%.2f\n", balance); // Viser summen i kr format
    }
    // Setter inn penger.
    public double depositMoney() {
        double amount;
        System.out.println("Enter an amount for deposit");
        amount = s.nextDouble();

        if (amount < 0) {
            System.out.println("Amount must be positive, try again!");
            return 0;
        } else {
            return amount;
        }


    }
    // Tar ut penger.
    public double withdraw(double balance) {
        double amountToWithdraw;
        System.out.println("Enter an amount you wish to withdraw");
        amountToWithdraw = s.nextDouble();

        if (amountToWithdraw > balance) {
            System.out.println("You have insufficient funds!");
            return 0;
        } else if (amountToWithdraw < 0) {
            System.out.println("Numbers must be positive, try again!!");
            return 0;
        } else {
            return amountToWithdraw;
        }
    }


}