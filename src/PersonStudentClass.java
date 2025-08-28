class PersonStudentClass {
    private String name;
    private int age;

    public PersonStudentClass(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    void personinfo(){
        System.out.println("Name " + name);
        System.out.println("Age " + age);
    }
}


