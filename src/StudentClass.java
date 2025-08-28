public class StudentClass {
    private int studentId;
    private String studentName;
    private int studentMarks;
    private int studentClass;

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getStudentMarks() {
        return studentMarks;
    }

    public void setStudentMarks(int studentMarks) {
        this.studentMarks = studentMarks;
    }

    public int getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(int studentClass) {
        this.studentClass = studentClass;
    }

    // Working methods
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Student Class: " + studentClass);
        System.out.println("Student Marks: " + studentMarks);
    }

    public void checkResult() {
        if (studentMarks >= 40) {
            System.out.println(studentName + " has Passed ");
        } else {
            System.out.println(studentName + " has Failed ");
        }
    }
}
