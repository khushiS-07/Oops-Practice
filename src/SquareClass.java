public class SquareClass {
    private double side;

    // Constructor
    public SquareClass(double side) {
        this.side = side;
    }

    // Getter and Setter
    public double getSide() {
        return side;
    }

    public void setSide(double side) {
        this.side = side;
    }

    // ToString Method
    @Override
    public String toString() {
        return "SquareObj{" +
                "side=" + side +
                '}';
    }

    // Working Methods
    public double perimeter() {
        return 4 * side;   // 4a
    }

    public double area() {
        return side * side;   // a²
    }

    public double diagonal() {
        return Math.sqrt(2) * side;   // a√2
    }

}
