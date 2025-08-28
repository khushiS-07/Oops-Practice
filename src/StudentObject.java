public class StudentObject {
    // Creating object of StudentClass
    public static void main(String[] args) {
        StudentClass student1 = new StudentClass();

        // Setting values using setters
        student1.setStudentId(101);
        student1.setStudentName("Khushi Saxena");
        student1.setStudentClass(12);
        student1.setStudentMarks(90);

        // Calling methods
        student1.displayDetails();
        student1.checkResult();

        System.out.println("-------------");

        // Creating another student object
        StudentClass student2 = new StudentClass();
        student2.setStudentId(102);
        student2.setStudentName("Rahul Verma");
        student2.setStudentClass(12);
        student2.setStudentMarks(35);

        student2.displayDetails();
        student2.checkResult();

    }
}
