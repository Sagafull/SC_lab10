package Observer;

import java.util.ArrayList;

import DataModule.Order;

public class OrderProsessor {
    private ArrayList<OrderObserver> Observers = new ArrayList<>();

    public void register(OrderObserver observer){
        Observers.add(observer);
    }

    public void unregister(OrderObserver observer){
        Observers.remove(observer);
    }

    public void processOrder(Order order){
        for(int i = 0; i< Observers.size();i++){
            Observers.get(i).update(order);
        }
    }
}
