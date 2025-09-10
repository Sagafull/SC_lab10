package DataModule;
public record Product(String id,String name,double price) {
    
    public Product(String id,String name,double price){
        this.id = id;
        this.name = name;
        this.price = price;
        checkRep();
    }

    private void checkRep(){
        if(this.price < 0){
            throw new RuntimeException("RI violated: price cannot be negative.");
        }
        if(this.name == null || this.name.isBlank()){
            throw new RuntimeException("RI violated: name cannot be null or blank.");
        }
        if(this.id == null || this.name.isBlank()){
            throw new RuntimeException("RI violated: id cannot be null or blank.");
        }
    }
}