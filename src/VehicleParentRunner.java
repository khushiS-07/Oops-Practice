public class VehicleParentRunner {
    public static void main(String[] args) {
        SupercarChildOfCar s1 = new SupercarChildOfCar("Mahindra","Thar Roxx", 330);
        s1.displayTopSpeed();
    }
}

//VehicleParent ---> GrandParent
//CarChildOfVehicle ---> Parent
//SupercarChildOfCar ---> Child
//VehicleParentRunner ---> Main.java
