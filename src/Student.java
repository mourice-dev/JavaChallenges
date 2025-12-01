public class Student {

    int id;
    String name;

}
class TestStudent{
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();

        s1.id = 101;
        s1.name = "COPAIN";

        s2.id = 121;
        s2.name = "NSHUTI";

        s3.id = 133;
        s3.name = "MUGISHA";

        System.out.println(s1.id + " " + s1.name);
        System.out.println(s2.id + " " + s2.name);
        System.out.println(s3.id + " " + s3.name);

    }
}

