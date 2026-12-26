public class T4Tester {
    public static void main(String[] args) {
        PurchaseSystem purchase = new PurchaseSystem("P001", 4.50, 20);
        purchase.computeTotalPrice();
        purchase.display();

        System.out.println();

        SugarPurchase sugar = new SugarPurchase("S001", 3.00, 10, 2.5);
        sugar.computeTotalPrice();
        sugar.display();
    }
}
