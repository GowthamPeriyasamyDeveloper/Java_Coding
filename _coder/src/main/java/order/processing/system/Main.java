package order.processing.system;

public class Main
{
    static void main() {

        Order order = new Order("ORD-001", PaymentMethod.CREDIT_CARD, 99.99);

        order.advanceStatus(); //placed -> confirmed
        order.advanceStatus(); // confirmed -> shipped

        order.getTotalWithFees();

        order.displayInfo();

        System.out.println("Cancel after shipping: " + order.cancel()); // false
    }
}
