class Student {
    int id, age;
    String name;

    // 1. Default constructor (no parameters)
    Student() {
        name = "";
        id = 0;
        age = 0;
    }

    // 2. Parameterized constructor (2 parameters)
    Student(int i, String n) {
        id = i;
        name = n;
        age = 15;
    }

    // 3. Parameterized constructor (3 parameters)
    Student(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }

    public static void main(String args[]) {
        Student s1 = new Student(1, "nd");
        Student s2 = new Student(2, "nd", 15);
        Student s3 = new Student();

        s1.display();
        s2.display();
        s3.display();
    }
}
