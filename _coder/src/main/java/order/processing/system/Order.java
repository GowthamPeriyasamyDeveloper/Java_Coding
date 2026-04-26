package order.processing.system;

public class Order
{
    private final String orderId;
    private OrderStatus orderStatus;
    private final PaymentMethod paymentMethod;
    private final double amount;

    public Order(String orderId, PaymentMethod paymentMethod , double amount)
    {
        this.orderId = orderId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.orderStatus = OrderStatus.PLACED;
    }

    public boolean advanceStatus()
    {
        return switch (orderStatus) {
            case PLACED -> {
                orderStatus = OrderStatus.CONFIRMED;
                yield true;
            }
            case CONFIRMED -> {
                orderStatus = OrderStatus.SHIPPED;
                yield true;
            }
            case SHIPPED -> {
                orderStatus = OrderStatus.DELIVERED;
                yield true;
            }
            default -> false;
        };
    }

    public boolean cancel()
    {
         if(orderStatus == OrderStatus.CONFIRMED ||
                 orderStatus == OrderStatus.PLACED )
         {
             orderStatus = OrderStatus.CANCELLED;
             return true;
         }

         else
         {
             return false;
         }

    }

    public double getTotalWithFees()
    {
        return amount + ( amount * paymentMethod.getFeePercent());
    }

    public void displayInfo()
    {
        System.out.printf("Order %s | Status: %s | Payment: %s | Amount: $%.2f (with fees: $%.2f)%n",
                orderId, orderStatus, paymentMethod.getDisplayName(), amount, getTotalWithFees());
    }

}
