// Grandparent class
class AnimalInheritence {
    public void speak() {
        System.out.println("Animal makes a sound.");
    }
}

// Parent class inheriting from Animal
class Mammal extends AnimalInheritence  {
    public void giveBirth() {
        System.out.println("Mammal gives live birth.");
    }
}

// Child class inheriting from Mammal
class Dog extends Mammal {
    @Override // Annotation to show this method overrides a parent method
    public void speak() {
        System.out.println("Woof!");
    }
}

