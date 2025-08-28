public class CircleObj {

    public static void main(String[] args) {
        // Create Circle Objects
        CircleClass c1 = new CircleClass(5);   // radius = 5
        CircleClass c2 = new CircleClass(10);  // radius = 10

        // Print object details
        System.out.println(c1);
        System.out.println("Radius: " + c1.getRadius());
        System.out.println("Diameter: " + c1.diameter());
        System.out.println("Circumference: " + c1.circumference());
        System.out.println("Area: " + c1.area());

        System.out.println();

        System.out.println(c2);
        System.out.println("Radius: " + c2.getRadius());
        System.out.println("Diameter: " + c2.diameter());
        System.out.println("Circumference: " + c2.circumference());
        System.out.println("Area: " + c2.area());

        // Change radius using setter
        c1.setRadius(7);
        System.out.println("\nAfter updating radius of c1:");
        System.out.println("New Radius: " + c1.getRadius());
        System.out.println("New Circumference: " + c1.circumference());
        System.out.println("New Area: " + c1.area());
    }


}
