package Decorator.Concrete_Decorators;

import Decorator.Shipment;
import Decorator.ShipmentDecorator;

public class GiftWrapDecorator extends ShipmentDecorator {

    public GiftWrapDecorator(Shipment shipment) {
        super(shipment);
        
    }

    @Override
    public String getInfo() {
        String gift = super.getInfo() + " + Gift Warpped";
        return gift;
    }

    @Override
    public double getCost() {
        double cost = super.getCost() + 50;
        return cost;
    }
    
}
