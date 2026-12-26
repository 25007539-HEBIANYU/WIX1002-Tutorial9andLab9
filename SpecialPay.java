public class SpecialPay extends PaySystem {

    public SpecialPay(double payRate, double hours) {
        super(payRate, hours);
    }

    @Override
    public double totalPay() {
        return super.totalPay() * 1.30;
    }
}
