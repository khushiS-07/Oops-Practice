public class StudentManageObj {
    public static void main(String[] args) {
        StudentManageMethods school = new StudentManageClass(21, "khushi", 88, 89, 100);
        System.out.println(school.calculateAverage());
        System.out.println(school.getGrade());
        System.out.println(school.isPass());
        school.printResult();
    }
}
