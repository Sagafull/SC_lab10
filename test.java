import java.util.LinkedList;
import java.util.List;

import DataModule.*;
import Decorator.*;
import Decorator.Concrete_Decorators.*;
import Decorator.Concrete_Shipments.*;
import Observer.*;
import Observer.Concrete_Observers.*;
import Strategy.*;
import Strategy.Concrete_Strategies.*;


public class test {
    static int passcount;
    static int failedcount;
    public static void check(String name,boolean condition){
        if(condition){
            System.out.println(name+ " passed");
            passcount++;
        }
        else{
            System.out.println(name+ " failed");
            failedcount++;
        }
    }
    
    
    public static void main(String[] args) {
        List<Product> cart1 = new LinkedList<>();
        Product carrot = new Product("001", "carrot", 10);
        Product soda = new Product("002", "soda", 10);
        

        cart1.add(carrot);
        cart1.add(soda);
        System.out.println("----------Add Item test----------");
        check("add Item",cart1.get(0).id().equals("001"));
        try {
            Product ketchup = new Product("", null, -5);
            
        } catch (Exception e) {
           System.out.println("add Product Exception pass");
           passcount++;
        }
        
        Order order1 = new Order("001", cart1, "test@email");

        System.out.println("----------Order test----------");
        System.out.println("try getting product from order:");
        order1.products().add(soda);
        System.out.println(order1.products().get(2));
        order1.products().remove(soda);

        OrderCalculator calculator = new OrderCalculator();
        DiscountStrategy deafaultstra = new Default();
        DiscountStrategy fix = new FixedDiscount(10);
        DiscountStrategy fix2 = new FixedDiscount(100);
        DiscountStrategy percent = new PercentageDiscount(0.5);

        System.out.println("----------DiscountStrategy Test----------");
        check("Deafault price without discount", calculator.calculateFinalPrice(order1, deafaultstra) == 20);
        check("FixDiscountStrategy calulation", calculator.calculateFinalPrice(order1, fix) == 10);
        check("FixDiscountStrategy items price are lower than discont", calculator.calculateFinalPrice(order1, fix2) == 0);
        check("PercentDiscountStrategy calulation", calculator.calculateFinalPrice(order1, percent) == 10);

        
       
        ShipmentFactory shipmentfactory = new ShipmentFactory();
        Shipment shipment1 = shipmentfactory.createShipment("STANDART");
        Shipment shipment2 = shipmentfactory.createShipment("EXPRESS");

        System.out.println("----------Shipment info----------");
        System.out.println("Standart shipment+---");
        System.out.println("Info: "+shipment1.getInfo());
        System.out.println("Cost: "+shipment1.getCost());
        System.out.println("Express shipment+---");
        System.out.println("Info: "+shipment2.getInfo());
        System.out.println("Cost: "+shipment2.getCost());
        
        GiftWrapDecorator gift = new GiftWrapDecorator(shipment1);
        InsuranceDecorator insurance = new InsuranceDecorator(gift);

        System.out.println("----------Decorator Test----------");
        check("Gift warpped",gift.getInfo().equals("Standard Delivery + Gift Warpped"));
        System.out.println("+result: "+gift.getInfo());
        check("Gift cost",gift.getCost() == 100);
        System.out.println("+result: "+gift.getCost());
        check("Insurant + Gift warpped", insurance.getInfo().equals("Standard Delivery + Gift Warpped + Insurant"));
        System.out.println("+result: "+insurance.getInfo());
        check("Gift warpped + Insurance cost",insurance.getCost() == 200);
        System.out.println("+result: "+insurance.getCost());

        System.out.println("----------final order cost----------");
        check("product price + shipment price",calculator.calculateFinalPrice(order1, percent) + insurance.getCost() == 210);

        OrderProsessor prosessor = new OrderProsessor();
        InventoryService invservice = new InventoryService();
        EmailService emailService = new EmailService();

        prosessor.register(emailService);
        prosessor.register(invservice);
        System.out.println("----------OrderObserver Test----------");
        prosessor.processOrder(order1);
        

        System.out.println("\n--------------------------");
        System.out.println("--- Test Summary ---");
        System.out.println("Passed: " + passcount + ", Failed: " + failedcount);
        if (failedcount == 0) {
            System.out.println("Excellent! All tests passed!");
        } else {
            System.out.println("Some tests failed.");
        }

      
        

    }
}
