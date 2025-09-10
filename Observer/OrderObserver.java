package Observer;

import DataModule.Order;

public interface OrderObserver {
    void update(Order order);
}
