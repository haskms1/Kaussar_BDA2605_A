public class Motorcycle extends Vehicle{
     private boolean hasSideCar;

     public Motorcycle(String brand, int year, boolean hadSideCar){
         super(brand, year);
         this.hasSideCar=hadSideCar;
     }
     @Override
     public void startEngine(){
         System.out.println(brand+" motorcycle starts");
         System.out.println("sidecar: "+(hasSideCar? "yes" : "no"));
     }
     @Override
     public void stopEngine(){
         System.out.println(brand+" motorcycle stops ");
     }
}
