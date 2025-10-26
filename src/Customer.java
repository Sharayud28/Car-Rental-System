public class Customer {
    private String CustomerID;
    private String name;
    
    public Customer(String CustomerID,String name){
        this.CustomerID=CustomerID;
        this.name=name;
    }
    public String getCustomerId(){
        return CustomerID;
    }
    public String getname(){
        return name;
    }
    
}
