package Constructor;

    class Student {
    private String name;
    private int roll;
    private  int age;

    Student(String name, int roll, int age){
         this.name = name;
         this.roll = roll;
         this.age = age;
    }

    public void disp() {
        System.out.println(name);
        System.out.println(roll);
        System.out.println(age);
    }
}
