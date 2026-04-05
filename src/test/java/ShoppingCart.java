public class ShoppingCart {

    double totalPrice;

    public void addProduct(double price) {
        if (price > 0) {
            totalPrice += price;
            System.out.println("Adăugat produs de: " + price + " RON.");
        }
    }

    public void removeProduct(double price) {

        if (totalPrice - price < 0) {
            System.out.println("Eroare: Nu poți șterge un produs mai scump decât totalul coșului!");
        } else if (price > 0) {
            totalPrice -= price;
            System.out.println("Șters produs de: " + price + " RON.");
        }
    }

    public double getTotal() {
        return totalPrice;
    }

    public static void main(String[] args) {
        ShoppingCart cos = new ShoppingCart();
        cos.addProduct(150.5);
        cos.addProduct(45.0);
        cos.addProduct(200.0);
        System.out.println("Total intermediar: " + cos.getTotal() + " RON.\n");
        cos.removeProduct(45.0);
        System.out.println("Total de plată: " + cos.getTotal() + " RON.");
    }
}