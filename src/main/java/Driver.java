public class Driver {
    private String name;
    private String LicenseNum;

    public Driver(String name, String LicenseNum){
        this.name=name;
        this.LicenseNum=LicenseNum;
    }
    public void displayDriverInfo(){
        System.out.println("Driver: "+name+", License:"+LicenseNum);
    }
}
