public class Receipt {

    public void Receipt(String transaction, double amount, double balance){
        System.out.println("╔══════════════════════════════════════════════════════════════╗");
        System.out.println("║                          RECEIPT                             ║");
        System.out.println("║==============================================================║");
        System.out.println("║                    MALIPAY BANK / ATM                        ║ ");
        System.out.println("║==============================================================║");
        System.out.println("║        " + transaction.toUpperCase());
        System.out.printf("║      PHP %.2f%n", amount );

        System.out.println("║--------------------------------------------------------------║");
        //NOT FINALIZED
        System.out.println("║ Card: DEBIT ****4821                                         ║");
        System.out.println("║ Account: CHECKING                                            ║");
        //NOT FINALIZED

        System.out.println("║--------------------------------------------------------------║");
        System.out.println("║ Date: 12/01/2026                                             ║");
        System.out.println("║ Time: 10:52 PM                                               ║");

        System.out.println("║--------------------------------------------------------------║");
        System.out.println("║ Transaction: " + transaction);
        System.out.printf("║ Amount: PHP %.2f%n", amount );

        System.out.println("║--------------------------------------------------------------║");
        System.out.printf("║ Available Balance: PHP %.2f%n", balance);

        System.out.println("║--------------------------------------------------------------║");
        System.out.println("║ Holy Cross of Davao College                                  ║");
        System.out.println("║ Davao City, Philippines                                      ║");

        System.out.println("║--------------------------------------------------------------║");
        System.out.println("║                                                              ║");
        System.out.println("║ Thank you for banking with us!                               ║");
        System.out.println("║ Please keep this receipt.                                    ║");
        System.out.println("║                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════╝");
    }
}
