package Strategy.Concrete_Strategies;

import DataModule.Order;
import Strategy.DiscountStrategy;

public class FixedDiscount implements DiscountStrategy {
    private double discount;
    public FixedDiscount(double discount){
        this.discount = discount;
    }
    
    @Override
    public double applyDiscount(Order order) {
        if(discount < order.getTotalPrice()){
            return discount;
        }
        else{
            return order.getTotalPrice();
        }
    }
    
}
