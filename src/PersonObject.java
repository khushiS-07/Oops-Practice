public class PersonObject {
    public static void main(String[] args) {
        PersonClass person = new PersonClass();

        person.setPersonName("Khushi Saxena");
        person.setPersonAge(22);
        person.setPersonProfession("Software Engineer");
        person.setPersonMobileNumber(9876543210L);

        person.displayDetails();
        person.checkAge();
    }
    }

