import java.util.List;

public class WorkingStudent extends Student {
    private double salary;

    WorkingStudent() {}

    WorkingStudent(int studentId, String studentName, List<Double> marks, double salary)
    {
        super(studentId, studentName, marks);
        this.salary = salary;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // working methods ;

    double annualPackage(double allowance, double pf)
    {
        return (salary * 12) + (allowance + pf);
    }

    @Override
    public double average()
    {
        double sum = 0;
        int length = getMarks().size();
        for(double value : getMarks())
        {
            sum = sum + value;
        }

        if(sum < 33)
            sum = sum + 15;

        return sum / length ;
    }

    @Override
    public String toString() {
        return "WorkingStudent{" +
                "name=" + getStudentName()+
                "Marks=" + getMarks() +
                "salary=" + salary +
                '}';
    }
}
