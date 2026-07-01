import java.util.*;

public class ATMMenu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 1000;
        boolean flag = true;

        while(flag) {

            System.out.println("Enter 1 : Check Balance");
            System.out.println("Enter 2 : Deposit");
            System.out.println("Enter 3 : Withdraw");
            System.out.println("Enter 4 : Exit");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    System.out.println("Your balance is Rs." + balance);
                    break;

                case 2:
                    System.out.println("Enter deposit amount");
                    double deposit = sc.nextDouble();

                    balance = balance + deposit;

                    System.out.println("Amount deposited successfully");
                    break;

                case 3:
                    System.out.println("Enter withdrawal amount");
                    double withdraw = sc.nextDouble();

                    if(withdraw <= balance) {

                        balance = balance - withdraw;

                        System.out.println("Amount withdrawn successfully");

                    } else {

                        System.out.println("Insufficient Balance");

                    }

                    break;

                case 4:
                    flag = false;

                    System.out.println("Thank you for using our services");
                    break;

                default:
                    System.out.println("Invalid choice, try again");

            }

        }

    }
}