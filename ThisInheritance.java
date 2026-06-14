// Parent class
class Animal1 {
    String name;

    Animal1(String name) {
        this.name = name; // this refers to current class variable
    }

    void display() {
        System.out.println("Animal name: " + this.name);
    }
}

// Child class
class Dog extends Animal1 {

    Dog(String name) {
        super(name); // calls parent constructor
    }

    void show() {
        this.display(); // calling current object method
        System.out.println("Inside Dog class");
    }
}

public class ThisInheritance {
    public static void main(String[] args) {

        Dog d = new Dog("Tommy");
        d.show();
    }
}