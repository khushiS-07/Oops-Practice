public class CircleClass {
    private double radius;


    //Constructor
    public CircleClass(double radius) {
        this.radius = radius;

    }


    //Getter and Setter
    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }



    //Tostring Methods
    @Override
    public String toString() {
        return "CircleObj{" +
                "radius=" + radius +
                '}';
    }

    //Working Methods
    public double circumference(){
        return 2 * 3.14 * this.radius;
    }

    public double area(){
        return 3.14 * (this.radius*this.radius);
    }

    public double diameter() {
        return 2 * radius;
    }

}
