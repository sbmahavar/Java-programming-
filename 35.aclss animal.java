class Animal {
    void eat() {
        System.out.println("eating...");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("barking...");
    }
}

class Demo {
    public static void main(String args[]) {
        Dog d = new Dog();
        d.bark();
        d.eat();
    }
}


class Person {
    Person() {
        System.out.println("Constructor of Person class");
    }
}

class Employee extends Person {
    Employee() {
        System.out.println("Constructor of Employee class");
    }

    public static void main(String args[]) {
        Employee e1 = new Employee();
    }
}
