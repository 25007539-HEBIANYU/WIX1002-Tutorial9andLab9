public class T3Tester {
    public static void main(String[] args) {
        RegularPay regular = new RegularPay(25.00, 10);
        regular.displayTotalPayment();

        SpecialPay special = new SpecialPay(25.00, 10);
        special.displayTotalPayment();
    }
}
