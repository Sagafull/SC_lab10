package Strategy.Concrete_Strategies;

import DataModule.Order;
import Strategy.DiscountStrategy;

public class Default implements DiscountStrategy {

    @Override
    public double applyDiscount(Order order) {
        return 0;
    }
    
}
