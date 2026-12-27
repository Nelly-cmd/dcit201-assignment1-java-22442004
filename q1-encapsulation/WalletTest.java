// Name: Nelson Amoako Yeboah | Student ID: 22442004 | Question: Q1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet nelson = new MoMoWallet("Nelson Yeboah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "1234");

        // 1. Valid and invalid deposit
        System.out.println("Valid deposit (6000): " + nelson.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + nelson.deposit(-50.0));

        // 2. Withdrawal with wrong PIN
        System.out.println("Withdraw wrong PIN: " + nelson.withdraw(200.0, "9999"));

        // 3. Successful withdrawal
        System.out.println("Withdraw 500 (valid): " + nelson.withdraw(500.0, "1234"));

        // 4. Transfer between wallets (plus invalid checks)
        System.out.println("Transfer to null: " + nelson.transfer(null, 100.0, "1234"));
        System.out.println("Transfer to self: " + nelson.transfer(nelson, 100.0, "1234"));
        System.out.println("Transfer 1000 to Kwame: " + nelson.transfer(kwame, 1000.0, "1234"));

        // 5. Withdrawal larger than balance
        System.out.println("Withdraw larger than balance: " + nelson.withdraw(99999.0, "1234"));

        // 6. Withdrawal that breaks the daily limit (500 + 1000 + 3600 = 5100 > 5000)
        System.out.println("Withdraw over daily limit: " + nelson.withdraw(3600.0, "1234"));

        // 7. PIN change
        System.out.println("Change PIN (wrong old): " + nelson.changePin("0000", "2222"));
        System.out.println("Change PIN (invalid new): " + nelson.changePin("1234", "12"));
        System.out.println("Change PIN (valid): " + nelson.changePin("1234", "2222"));

        // 8. Invalid phone number caught
        try {
            new MoMoWallet("Kofi Mensah", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        // Final wallets
        System.out.println("--- Final Wallets ---");
        System.out.println(nelson + " | Txns: " + nelson.getTransactionCount());
        System.out.println(kwame + " | Txns: " + kwame.getTransactionCount());
    }
}