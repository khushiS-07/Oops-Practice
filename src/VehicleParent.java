public class VehicleParent {
    private String brand;

    public VehicleParent(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void vehicleDisplay(){
        System.out.println("Brand : " + brand);
    }
}

//VehicleParent ---> GrandParent
//CarChildOfVehicle ---> Parent
//SupercarChildOfCar ---> Child
//VehicleParentRunner ---> Main.java
