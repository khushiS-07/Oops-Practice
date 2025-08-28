public class PersonClass {
    private int personAge;
    private String personName;
    private String personProfession;
    private long personMobileNumber;

    public int getPersonAge() {
        return personAge;
    }

    public void setPersonAge(int personAge) {
        this.personAge = personAge;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getPersonProfession() {
        return personProfession;
    }

    public void setPersonProfession(String personProfession) {
        this.personProfession = personProfession;
    }

    public long getPersonMobileNumber() {
        return personMobileNumber;
    }

    public void setPersonMobileNumber(long personMobileNumber) {
        String number = String.valueOf(personMobileNumber);

        if (number.length() == 10) {
            this.personMobileNumber = personMobileNumber;
        } else {
            System.out.println("Invalid Mobile Number: " + personMobileNumber +
                    " (must be exactly 10 digits)");
        }
    }

    public void displayDetails() {
        System.out.println("Person Name: " + personName);
        System.out.println("Person Age: " + personAge);
        System.out.println("Person Profession: " + personProfession);
        System.out.println("Person Mobile Number: " + personMobileNumber);

    }

    public void checkAge(){
        if(personAge >= 18){
            System.out.println(personName + " is Adult");
        }
        else{
            System.out.println(personName + " is to young ");
        }
    }



}
