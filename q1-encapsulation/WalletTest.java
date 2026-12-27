// Name: Richmond Odumanye
// Student ID: 22474236
// Question 1: Encapsulation

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kofi Asare", "0559876543", "5678");

        // Valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(6000));

        // Invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(0));

        // Withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(500, "9999"));

        // Successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(1000, "1234"));

        // Transfer between wallets
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 1500, "1234"));

        // Withdrawal larger than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(10000, "1234"));

        // Withdrawal that breaks daily limit
        System.out.println("Withdrawal above daily limit: "
                + wallet1.withdraw(2600, "1234"));

        // Change PIN
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // Invalid phone number
        try {
            MoMoWallet wallet3 = new MoMoWallet(
                    "John", "1234567890", "1111");

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: "
                    + e.getMessage());
        }

        // Print both wallets
        System.out.println("\nFinal wallet details:");
        System.out.println(wallet1);
        System.out.println(wallet2);
    }
}