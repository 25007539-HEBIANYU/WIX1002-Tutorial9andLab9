public class PaySystem {
    protected double payRate;
    protected double hours;

    public PaySystem(double payRate, double hours) {
        this.payRate = payRate;
        this.hours = hours;
    }

    public double totalPay() {
        return payRate * hours;
    }

    public void displayTotalPayment() {
        System.out.println("Total Payment: RM" + totalPay());
    }
}
