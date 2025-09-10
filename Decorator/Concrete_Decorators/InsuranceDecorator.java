package Decorator.Concrete_Decorators;

import DataModule.Order;
import Decorator.Shipment;
import Decorator.ShipmentDecorator;

public class InsuranceDecorator extends ShipmentDecorator {
    public InsuranceDecorator(Shipment shipment) {
        super(shipment);
    }

    @Override
    public String getInfo() {
        String insurant = super.getInfo() + " + Insurant";
        return insurant;
    }

    @Override
    public double getCost() {
        double cost = super.getCost() + 100;
        return cost;
    }
    
}
