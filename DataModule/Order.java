package DataModule;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public record Order(String order,List<Product> products,String customerEmail ){

    public Order(String order,List<Product> products,String customerEmail){
        this.order= order;
        this.products = products;
        this.customerEmail = customerEmail;
    }

    public void checkRep(){
        if(this.order == null || this.order.isBlank()){
            throw new RuntimeException("RI violated: order can't be null or blank");
        }
        if(this.customerEmail == null || this.customerEmail.isBlank()){
            throw new RuntimeException("RI violated: customerEmail can't be null or blank");
        }
        List<Product> seenProducts = new LinkedList<>();
        for (Product product : products) {
            if (products == null) {
                throw new RuntimeException("RI violated: product contains a null item.");
            }
        }
    }
        

    public double getTotalPrice(){
        double totalprice = products.stream().map(p -> p.price()).reduce(0.0, (subtotal,element) -> subtotal + element);
        return totalprice;
    }
}


