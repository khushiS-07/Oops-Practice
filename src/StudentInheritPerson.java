public class StudentInheritPerson extends PersonStudentClass{
    private int studentId;

    public StudentInheritPerson(String name, int age, int studentId) {
        super(name, age);
        this.studentId = studentId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    void studentinfo(){
        personinfo();
        System.out.println("Student Id " + studentId);
    }
}
