public class ChildofEmployManager extends EmployeParent{

    public ChildofEmployManager(String name, double salary) {
        super(name, salary);
    }

    public void manageTeam(){
        System.out.println(getName() + " is Manager of the Company and " +
                "Salary of this employ is " + getSalary());

    }

    //ChildofEmployManager --> Child1
    //ChildofEmployDeveloper -->Child2
    //Parent -->EmployeParent
    //EmployeParentRunner ---> Testing
}
