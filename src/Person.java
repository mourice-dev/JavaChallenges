public class Person {
    int age;
    String name;
    // constructor
    public Person (int age, String name) {
        this.name = name;
        this.age = age;

    }
    //other method
    public  void display(){
        System.out.println("your Age is: " + this.age + " name: " + this.name);
    }

    // method main
    public static void main(String[] args) {
        // objects
        Person p1 = new Person (12," Nshuti Maurice");
        Person p2 = new Person (15," Mugisha Eli");

        //fuction call
        p1.display();
        p2.display();
    }
}
