package Strategy;

import DataModule.Order;

public interface DiscountStrategy {
    double applyDiscount(Order order);
}
