package Decorator;

import Decorator.Concrete_Shipments.ExpressShipment;
import Decorator.Concrete_Shipments.StandardShipment;

public class ShipmentFactory {
    
    public Shipment createShipment(String type){
        if(type.equals("STANDART")){
            return new StandardShipment();
        }
        else if(type.equals("EXPRESS")){
            return new ExpressShipment();
        }
        else{
            throw new RuntimeException("Delivery type not found");
        }


    }
}
