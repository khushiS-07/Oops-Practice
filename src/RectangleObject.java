public class RectangleObject {
    public static void main(String[] args) {
        // testing :
//        Rectangle r = new Rectangle("xaomi m2", "red", 6.8, 5);
        RectangleClass r = new RectangleClass(6.1,4.1);


        if(r.isSquare())
        {
            System.out.println("this is blackberry mobile");
        }
        else
        {
            System.out.println("your mobile is perfect rectangle.");
        }
        System.out.println(r.toString()); // 15th line tak object without data hai.
        r.setName("mobile");
        r.setColor("pink");
        r.setLength(6.1);
        r.setBreadth(6.1);
        System.out.println( r.toString() );
    }

}
