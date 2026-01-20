package constructOverloading;

public class Student {
    int roll;
    String name;
    Student() {
        roll = 77;
        name = "Osama";
    }

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;

    }
    void disp() {
        System.out.println(roll);
        System.out.println(name);

    }
}
