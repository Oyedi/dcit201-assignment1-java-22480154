// Name: NANCY OYEDI TEYE | Student ID: 22480154 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "5678");

        System.out.println("Valid deposit: " + ama.deposit(7000));
        System.out.println("Invalid deposit: " + ama.deposit(0));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(500, "0000"));
        System.out.println("Successful withdrawal: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer to Kojo: " + ama.transfer(kojo, 1000, "1234"));
        System.out.println("Withdrawal above balance: " + ama.withdraw(6000, "1234"));
        System.out.println("Withdrawal exceeding daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "4321"));
        try {
            new MoMoWallet("Invalid User", "1234567890", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone caught: " + ex.getMessage());
        }
        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
    }
}
