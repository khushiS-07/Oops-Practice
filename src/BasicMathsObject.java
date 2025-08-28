public class BasicMathsObject {
    public static void main(String[] args) {
        BasicMathsClass obj = new BasicMathsClass();

        obj.setAdd(BasicMathsClass.addition(20, 10));
        obj.setSub(BasicMathsClass.subtract(20, 10));
        obj.setMul(BasicMathsClass.multiply(20, 10));
        obj.setsqr(BasicMathsClass.square(7));


        System.out.println("Addition: " + obj.getAdd());
        System.out.println("Subtraction: " + obj.getSub());
        System.out.println("Multiplication: " + obj.getMul());
        System.out.println("Square: " + obj.getsqr());

    }
}
