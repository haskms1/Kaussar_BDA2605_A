public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year){
        this.brand=brand;
        this.year= year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();

    public void displayInfo(){
        System.out.println("brand: "+brand+", year: "+year);
    }
    void showDriver(){
        if (driver!=null){
            driver.displayDriverInfo();
        } else{
            System.out.println("no driver assigned");
        }
    }

    public void setDriver(Driver driver) {
        this.driver=driver;
    }
}
