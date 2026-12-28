public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet w1 = new MoMoWallet("Fiifi Arhin", "0245678901", "2468");
        MoMoWallet w2 = new MoMoWallet("Kwesi Boateng", "0543210987", "1357");

        System.out.println("Deposit ok: " + w1.deposit(3000));
        System.out.println("Deposit bad: " + w1.deposit(-20));
        System.out.println("Wrong PIN: " + w1.withdraw(100, "0000"));
        System.out.println("Withdraw ok: " + w1.withdraw(500, "2468"));
        System.out.println("Transfer ok: " + w1.transfer(w2, 400, "2468"));
        System.out.println("Too much: " + w2.withdraw(900, "1357"));
        System.out.println("Over limit: " + w1.withdraw(4800, "2468"));
        System.out.println("PIN change: " + w1.changePin("2468", "8642"));

        try {
            new MoMoWallet("Bad Phone", "02412", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught bad phone: " + e.getMessage());
        }

        System.out.println(w1);
        System.out.println(w2);
    }
}