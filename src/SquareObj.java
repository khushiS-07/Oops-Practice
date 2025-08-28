public class SquareObj {
    public static void main(String[] args) {
        // Create Square Objects
        SquareClass s1 = new SquareClass(4);  // side = 4
        SquareClass s2 = new SquareClass(7);  // side = 7

        // Print object details
        System.out.println(s1);
        System.out.println("Side: " + s1.getSide());
        System.out.println("Perimeter: " + s1.perimeter());
        System.out.println("Area: " + s1.area());
        System.out.println("Diagonal: " + s1.diagonal());

        System.out.println();

        System.out.println(s2);
        System.out.println("Side: " + s2.getSide());
        System.out.println("Perimeter: " + s2.perimeter());
        System.out.println("Area: " + s2.area());
        System.out.println("Diagonal: " + s2.diagonal());

        // Change side using setter
        s1.setSide(10);
        System.out.println("\nAfter updating side of s1:");
        System.out.println("New Side: " + s1.getSide());
        System.out.println("New Perimeter: " + s1.perimeter());
        System.out.println("New Area: " + s1.area());
        System.out.println("New Diagonal: " + s1.diagonal());
    }
}
