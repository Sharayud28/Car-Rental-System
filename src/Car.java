public class Car {
   private String carID;
   private String brand;
   private String model;
   private double basePricePeDay;
   private boolean isAvailable;

   public Car( String carID,String brand,String model, double basePricePeDay)
{
    this.carID=carID;
    this.brand=brand;
    this.model=model;
    this.basePricePeDay=basePricePeDay;
    this.isAvailable=true;
}
public String getCarID(){
    return carID;
}
public String getBrandName(){
    return brand;
}
public String getModel(){
    return model;
}
public double calculatePrice(int rentalDays){
    return basePricePeDay*rentalDays;
}
public boolean isAvailable(){
    return isAvailable;
}
public void rent(){
    isAvailable=false;
}
public void returnCar(){
    isAvailable=true;
}

}