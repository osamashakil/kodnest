public class Test {
    public static void main(String[] args) {
        Student s1 = new Student();

        s1.setData(2, "Osama", 88.99f);;
//        System.out.println(s1.getName());
//        System.out.println(s1.getPercentage());
//        System.out.println(s1.getRoll());


        StudentX s2 = new StudentX();
        s2.setData(1,45,"Osama shakil");
        s2.disp();

        StudentX s3 = new StudentX();
        s3.setData(2, 4.6, "Sarah");
        s3.disp();



    }
}
