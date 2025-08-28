public class BasicMathsClass {
    private int add;
    private int sub;
    private int mul;
    private int sqr;

    public int getAdd() {
        return add;
    }

    public void setAdd(int add) {
        this.add = add;
    }

    public int getSub() {
        return sub;
    }

    public void setSub(int sub) {
        this.sub = sub;
    }

    public int getMul() {
        return mul;
    }

    public void setMul(int mul) {
        this.mul = mul;
    }

    public int getsqr() {
        return sqr;
    }

    public void setsqr(int sqr) {
        this.sqr = sqr;
    }

    public static int addition(int a, int b){
        return a + b;
    }

    public static int subtract(int a, int b){
        return a - b;
    }

    public static int multiply(int a, int b){
        return a*b;
    }

    public static int square(int a){
        return a*a;
    }
}
