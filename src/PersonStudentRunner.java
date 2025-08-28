public class PersonStudentRunner {
    public static void main(String[] args) {
        StudentInheritPerson s1 = new StudentInheritPerson("khushi", 22, 101);

        s1.studentinfo();

        System.out.println("-------------------------");
        s1.setName("Sakshi");
        s1.setAge(23);
        s1.setStudentId(201);
        s1.studentinfo();
    }

}
