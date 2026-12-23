// Name: Griffith Nana Baffour Berko
// Student ID: 22437503
// Question 1: Encapsulation

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Kofi withdraws more than balance: " + kofi.withdraw(2000, "5678"));
        System.out.println("Break daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN with wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw with old PIN: " + ama.withdraw(10, "1234"));
        System.out.println("Withdraw with new PIN: " + ama.withdraw(10, "4321"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Bad PIN", "0241111111", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}