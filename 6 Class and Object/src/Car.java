public class Car {
    int noOfWheels;
    String color;
    float maxSpeed;
    float currentFuelInLiters;
    int noOfSheet;

    public void drive(){
        if(currentFuelInLiters==0){
            System.out.println("Car is out if Fuel");
        }
        else if(currentFuelInLiters<5){
            System.out.println("Car is in reserved mode, please refuel");
            currentFuelInLiters--;
        }
        else {
            System.out.println("Car is Driving");
            currentFuelInLiters--;
        }
    }

    public void addFuel(float fuel){
        currentFuelInLiters+=fuel;
    }

    public float getFuelInLiterLevel(){
        return currentFuelInLiters;

    }
}
