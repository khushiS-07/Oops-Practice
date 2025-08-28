public class EmployeParentRunner {
    public static void main(String[] args) {
        ChildofEmployManager m1 = new ChildofEmployManager("Khushi", 75000);
        m1.displayInfo();
        m1.manageTeam();

        System.out.println();

        ChildofEmployDeveloper d1 = new ChildofEmployDeveloper("Suraj", 65000);
        d1.displayInfo();
        d1.writeCode();
    }
}

//ChildofEmployManager --> Child1
//ChildofEmployDeveloper -->Child2
//Parent -->EmployeParent
//EmployeParentRunner ---> Testing
