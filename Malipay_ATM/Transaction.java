public class Transaction {

    public static void depositHistory(String[] history, int count, double amount){
        history[count] = "Deposit: ₱" + amount;
    }
    public static void withdrawHistory(String[] history, int count, double amount){
        history[count] = "Withdraw: ₱" + amount;
    }
    public static void transactionHistory(String[] history, int count){
        System.out.println("=======TRANSACTION HISTORY=======");
        if (count ==0) {
            System.out.println("No transaction yet");
        }else{
            for(int i = 0; i < count; i++){
                System.out.println((i + 1) + ". " + history[i]);
        }

        }
    }
}
