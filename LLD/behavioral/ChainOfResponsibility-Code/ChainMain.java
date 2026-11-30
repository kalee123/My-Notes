public class ChainMain {

    public static void main(String[] args) {
        System.out.println("Chain of Responsibility Pattern");

        NoteDispenser atm = new Dispenser2000();
        atm.setNext(new Dispenser500()).setNext(new Dispenser100());

        withdraw(atm, 3800);
        withdraw(atm, 700);
        withdraw(atm, 3850);

        NoteDispenser atmWithout2000 = new Dispenser500();
        atmWithout2000.setNext(new Dispenser100());

        System.out.println("\n--- ATM without 2000 notes ---");
        withdraw(atmWithout2000, 3800);
    }

    private static void withdraw(NoteDispenser atm, int amount) {
        System.out.println("\nWithdraw " + amount);
        atm.dispense(amount);
    }
}
