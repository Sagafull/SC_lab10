package Decorator;



public abstract class ShipmentDecorator implements Shipment{
    protected Shipment wrappedShipmen;

    public ShipmentDecorator(Shipment shipment){
        this.wrappedShipmen = shipment;
    }

    public String getInfo(){
        return wrappedShipmen.getInfo();
    }

    public double getCost(){
        return wrappedShipmen.getCost();
    }

    


}
