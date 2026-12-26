public class PurchaseSystem {
    protected String productCode;
    protected double unitPrice;
    protected int quantity;
    protected double totalPrice;

    public PurchaseSystem(String productCode, double unitPrice, int quantity) {
        this.productCode = productCode;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    public void computeTotalPrice() {
        totalPrice = unitPrice * quantity;
    }

    public void display() {
        System.out.println("Product Code: " + productCode);
        System.out.println("Unit Price: RM" + unitPrice);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Price: RM" + totalPrice);
    }
}
