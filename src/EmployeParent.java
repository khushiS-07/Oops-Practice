public class EmployeParent {
    private String name;
    private double salary;

    public EmployeParent(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Common method
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }

    //ChildofEmployManager --> Child1
    //ChildofEmployDeveloper -->Child2
    //Parent -->EmployeParent
    //EmployeParentRunner ---> Testing
}
