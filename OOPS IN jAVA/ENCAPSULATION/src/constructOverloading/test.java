package constructOverloading;

public class test {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.disp();
        Student s2 = new Student(33, "sarah");
        s2.disp();
    }
}
