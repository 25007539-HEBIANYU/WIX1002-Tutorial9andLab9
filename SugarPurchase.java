public class SugarPurchase extends PurchaseSystem {
    private double sugarWeight;

    public SugarPurchase(String productCode, double unitPrice, int quantity, double sugarWeight) {
        super(productCode, unitPrice, quantity);
        this.sugarWeight = sugarWeight;
    }

    @Override
    public void computeTotalPrice() {
        totalPrice = unitPrice * quantity * sugarWeight;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Sugar Weight: " + sugarWeight);
    }
}
