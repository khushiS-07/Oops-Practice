public class StudentManageClass implements StudentManageMethods {
    //Properties
    private int rollNumber;
    private String name;
    private double mark1, mark2, mark3;

    //Constructor
    public StudentManageClass(int rollNumber, String name, double mark1, double mark2, double mark3) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    //Getter & Setter
    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMark1() {
        return mark1;
    }

    public void setMark1(double mark1) {
        this.mark1 = mark1;
    }

    public double getMark2() {
        return mark2;
    }

    public void setMark2(double mark2) {
        this.mark2 = mark2;
    }

    public double getMark3() {
        return mark3;
    }

    public void setMark3(double mark3) {
        this.mark3 = mark3;
    }

    //Working Methods
    @Override
    public double calculateAverage() {
        if(mark1 <= 100 && mark2 <= 100 && mark3 <= 100){
           return (mark1 + mark2 + mark3) / 3.0;
        }
        else{
            System.out.println("Invaild Mark!");
            return 0;
        }
    }

    @Override
    public String getGrade() {
        double avg = calculateAverage();
        if(avg >= 85) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if(avg >= 35) return "D";
        else return "F";
    }

    @Override
    public boolean isPass() {
        return (mark1 >= 35 && mark2 >= 35 && mark3 >= 35);
    }

    @Override
    public void printResult() {
        System.out.println("Student Report:");
        System.out.print("Roll No: " + rollNumber + ", Name: " + name);
        System.out.print("Marks: " + mark1 + ", " + mark2 + ", " + mark3);
        System.out.print("Average: " + calculateAverage());
        System.out.print("Grade: " + getGrade());
        System.out.print("Status: " + (isPass() ? "Pass" : "Fail"));
    }

    public void updateMarks(int subjectNo, double mark) {
        switch (subjectNo) {
            case 1:
                mark1 = mark;
                break;
            case 2:
                mark2 = mark;
                break;
            case 3:
                mark3 = mark;
                break;
            default:
                System.out.println("Invalid subject number!");
        }
    }

    //toString Methods
    @Override
    public String toString() {
        return "StudentManageClass{" +
                "rollNumber=" + rollNumber +
                ", name='" + name + '\'' +
                ", mark1=" + mark1 +
                ", mark2=" + mark2 +
                ", mark3=" + mark3 +
                '}';
    }
}
