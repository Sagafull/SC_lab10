package Strategy;

import DataModule.Order;

public class OrderCalculator {
    public double calculateFinalPrice(Order order, DiscountStrategy strategy){
        double finalprice;
        finalprice = order.getTotalPrice() - strategy.applyDiscount(order);
        return finalprice;
    }
}
