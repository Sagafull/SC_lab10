package Observer.Concrete_Observers;

import DataModule.Order;
import Observer.OrderObserver;

public class EmailService implements OrderObserver {

    @Override
    public void update(Order order) {
        
        System.out.println("Comfrim email sent to: "+order.customerEmail());
    }
    
}
