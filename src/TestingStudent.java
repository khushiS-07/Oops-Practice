import java.sql.Array;
import java.util.ArrayList;
import java.util.List;

public class TestingStudent {
    public static void main(String[] args) {

        // user input :
        List<Double> marks = List.of(99.99, 88.99, 77.99, 66.99, 77.99);
        int id = 1;
        String name = "ramesh";
        double salary = 45000;


        // object :
        WorkingStudent s1 = new WorkingStudent(id, name,marks,salary);


        // methods :
        double annualSalary = s1.annualPackage(8000, 4500);


        // values print :
        System.out.println( annualSalary);

    }
}
