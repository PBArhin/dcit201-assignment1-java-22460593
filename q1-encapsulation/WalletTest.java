// Name: Paolo Buabeng Arhin
// Student ID: 22460593
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500, correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Kofi withdraws 1000 (more than balance): " + kofi.withdraw(1000, "5678"));
        System.out.println("Withdraw 4500 (breaks daily limit): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN, wrong old PIN: " + ama.changePin("9999", "4321"));
        System.out.println("Change PIN, bad new PIN: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN, valid: " + ama.changePin("1234", "4321"));

        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            new MoMoWallet("Esi Arthur", "0551112223", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
        System.out.println(ama);
        System.out.println(kofi);
    }
}
