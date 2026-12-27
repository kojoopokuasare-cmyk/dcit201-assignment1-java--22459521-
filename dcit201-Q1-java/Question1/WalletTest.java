public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        show("Valid deposit of 8000", ama.deposit(8000));
        show("Invalid deposit of -50", ama.deposit(-50));
        show("Withdraw 100 with wrong PIN", ama.withdraw(100, "0000"));
        show("Withdraw 1000 with correct PIN", ama.withdraw(1000, "1234"));
        show("Transfer 500 from Ama to Kofi", ama.transfer(kofi, 500, "1234"));
        show("Kofi withdraws 900 (more than balance)", kofi.withdraw(900, "5678"));
        // Ama has used 1500 of the 5000 limit, so 4000 more would exceed it
        show("Ama withdraws 4000 (breaks daily limit)", ama.withdraw(4000, "1234"));
        show("Ama changes PIN from 1234 to 4321", ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("Invalid phone number was accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: " + e.getMessage());
        }

        System.out.println();
        System.out.println(ama);
        System.out.println("Transactions: " + ama.getTransactionCount());
        System.out.println(kofi);
        System.out.println("Transactions: " + kofi.getTransactionCount());
    }

    private static void show(String action, boolean success) {
        System.out.println(action + ": " + (success ? "SUCCESS" : "REJECTED"));
    }
}
