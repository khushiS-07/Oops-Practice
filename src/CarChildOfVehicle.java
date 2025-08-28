public class CarChildOfVehicle extends VehicleParent{
    private String model;

    public CarChildOfVehicle(String brand, String model) {
        super(brand);
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void carDisplay(){
        vehicleDisplay();
        System.out.println("Model : "+ model);
    }
}

//VehicleParent ---> GrandParent
//CarChildOfVehicle ---> Parent
//SupercarChildOfCar ---> Child
//VehicleParentRunner ---> Main.java
