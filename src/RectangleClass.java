public class RectangleClass {
    private String name;
    private String color;
    private double length;
    private double breadth;

    // no-argument const :
    public RectangleClass()
    {
        this.name = "xyz";
        this.color = "black";
        this.length = 6;
        this.breadth = 4;
    }

    // required argument const :
    RectangleClass(double length, double breadth)
    {
        this.length = length;
        this.breadth = breadth ;
    }

    // all-argument const
    RectangleClass(String name, String color, double length, double breadth )
    {
        this.name = name;
        this.color = color;
        this.length = length;
        this.breadth = breadth;
    }

    // getter/setter :

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        if(length > 0)
            this.length = length;
        else
            this.length = 0;

    }

    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    public double area()
    {
        return this.length * this.breadth;
    }
    public double parim()
    {
        return 2 * (this.length + this.breadth);
    }

    // enquiry methods :
    public boolean isSquare()
    {
        return this.length == this.breadth;
    }

    // toString method :

    @Override
    public String toString() {
        return "Rectangle{" +
                "name='" + name + '\'' +
                ", color='" + color + '\'' +
                ", length=" + length +
                ", breadth=" + breadth +
                '}';
    }
}
