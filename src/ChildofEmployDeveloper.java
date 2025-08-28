public class ChildofEmployDeveloper extends EmployeParent {
    public ChildofEmployDeveloper(String name, double salary) {
        super(name, salary);
    }

    public void writeCode(){
        System.out.println(getName() + " is a developer of our Company" +
                " and salary of this employe is " + getSalary());
    }

    //ChildofEmployManager --> Child1
    //ChildofEmployDeveloper -->Child2
    //Parent -->EmployeParent
    //EmployeParentRunner ---> Testing
}
