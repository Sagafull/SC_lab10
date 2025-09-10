package Observer.Concrete_Observers;

import DataModule.Order;
import Observer.OrderObserver;

public class InventoryService implements OrderObserver{

    @Override
    public void update(Order order) {
       
        System.out.println("Inventory Update for order: "+ order.order());
    }
    
}
