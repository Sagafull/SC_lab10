package Decorator.Concrete_Shipments;
import Decorator.Shipment;

public class ExpressShipment implements Shipment {

    @Override
    public String getInfo() {
        return("Express Delivery");
    }

    @Override
    public double getCost() {
        return 100;
    }
    
}
