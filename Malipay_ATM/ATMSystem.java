//MAIN
import java.util.Scanner;
public class ATMSystem {
    public static void main(String[] args){
        double balance = 0;
        double amount;
        int choice;
        String pick = "";

        String[] history = new String[100];
        int count = 0;

        Receipt receipt = new Receipt();
        Transaction trans = new Transaction();

        Scanner input = new Scanner(System.in);
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                              ║");
        System.out.println("║                         WELCOME TO                           ║");
        System.out.println("║                  🏦 MALIPAY ATM BANK 🏦                      ║");
        System.out.println("║                                                              ║");
        System.out.println("║                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");


        do {
            System.out.println("===== MALIPAY ATM BANK =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Balance: " + balance);
                    break;

                case 2:
                    System.out.print("Enter money to deposit: ");
                    amount = input.nextDouble();

                    if(amount > 0) {
                        balance += amount;
                        System.out.println("Deposit Successfully!!");

                        System.out.print("Print receipt? (YES/NO): ");
                        pick = input.next();
                        if(pick.equalsIgnoreCase("yes")){
                            receipt.Receipt("Deposit", amount, balance);
                        }else{
                            System.out.println("Thankyou for depositing through our bank/atm!!!");
                        }

                    }else{
                        System.out.println("Invalid amount!");
                    }


                    trans.depositHistory(history, count, amount);
                    count++;
                    break;

                case 3:
                    System.out.println("Enter Amount of Money to Withdraw: ");
                    amount = input.nextDouble();

                    //if amount is greater than 0 which is (100 true/ 0 false and -1200 false)
                    if(amount > 0 && amount <= balance){
                        balance -= amount;
                        System.out.println("Successfully withdraw!!");
                        System.out.println("Print receipt? (YES/NO");
                        pick = input.next();
                        if(pick.equalsIgnoreCase("yes")){
                            receipt.Receipt("Withdrawal", amount, balance);
                        }else{
                            System.out.println("Thankyou for withdrawing through our bank/atm!!!");
                        }
                        trans.withdrawHistory(history, count, amount);
                        count++;
                    }else{
                        System.out.println("Invalid amount or insufficient balance!");
                    }
                    break;

                case 4:
                    trans.transactionHistory(history, count);
                    break;

                case 5:
                    System.out.println("Logging out...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);









        input.close();
    }
}
