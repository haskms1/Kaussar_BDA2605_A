public class Main{
    public static void main(String[] args){
        Car car=new Car("Hyundai", 2026, 4, " Petrol");
        Motorcycle motorcycle=new Motorcycle("Yamaha", 2023, false);
        Truck truck=new Truck("Volvo", 2020, 18.5, 3);
        Driver driver1= new Driver("Aisha", "KZ604190");
        Driver driver2=new Driver("Daria", "KZ403190");
        Driver driver3=new Driver("Kaussar", "KZ110037");

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver3);

        Vehicle[] vehicless= {car, motorcycle, truck};
        for(Vehicle vehicle:vehicless){
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.showDriver();
            System.out.println();
        }
    }
}
