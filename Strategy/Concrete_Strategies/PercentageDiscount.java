package Strategy.Concrete_Strategies;

import DataModule.Order;
import Strategy.DiscountStrategy;

public class PercentageDiscount implements DiscountStrategy {
    private double percent;

    public PercentageDiscount(double percent){
        this.percent = percent;
    }

    @Override
    public double applyDiscount(Order order) {
        double discount = order.getTotalPrice()*(percent);
        return discount;
    }
    
}
