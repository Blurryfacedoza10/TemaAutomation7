public class BankAccount {

    String ownerName;
    double balance;


    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("S-au depus: " + amount + " RON.");
        }
    }

    public void withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Eroare: Fonduri insuficiente pentru a retrage " + amount + " RON.");
        } else if (amount > 0) {
            balance -= amount;
            System.out.println("S-au retras: " + amount + " RON.");
        }
    }

    public void displayBalance() {
        System.out.println("Soldul curent al lui " + ownerName + " este: " + balance + " RON.\n");
    }

    public static void main(String[] args) {

        BankAccount cont = new BankAccount();
        cont.ownerName = "Geani ";
        cont.balance = 0.0;
        cont.deposit(500);
        cont.deposit(300);
        cont.displayBalance();
        cont.withdraw(1000);
        cont.withdraw(200);
        cont.displayBalance();
    }
}