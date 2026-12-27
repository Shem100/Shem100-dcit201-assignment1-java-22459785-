// NAME: AGYEKUM MICHEAL SHEM
// STUDENT ID: 22459785
// QUESTION : 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0531776560", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0207654321", "5678");

        System.out.println("Valid deposit: " + ama.deposit(3000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Wrong PIN withdrawal: " + ama.withdraw(200, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 700, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(5000, "1234"));
        ama.deposit(5000); // Add enough funds so the daily-limit rule is the reason for rejection.
        System.out.println("Withdrawal above daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }
}
