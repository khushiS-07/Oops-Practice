public class SupercarChildOfCar extends CarChildOfVehicle {
    private int topSpeed;

    public SupercarChildOfCar(String brand, String model, int topSpeed) {
        super(brand, model);
        this.topSpeed = topSpeed;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public void setTopSpeed(int topSpeed) {
        this.topSpeed = topSpeed;
    }

    public void displayTopSpeed() {
        carDisplay(); // Reuse parent + grandparent info
        System.out.println("Top Speed: " + topSpeed + " km/h");
    }
}

//VehicleParent ---> GrandParent
//CarChildOfVehicle ---> Parent
//SupercarChildOfCar ---> Child
//VehicleParentRunner ---> Main.java