public class Dog {
    static String name;
    String breed;
    //constructor
    public Dog(String name, String breed) {
        this.name = name;
        this.breed = breed;

    }
    //other method
    //setter
    public void setName(String name){
         this.name = name;
    }
    //getter
    public static String getName(){
        return name;
    }

    public  void display(){
        System.out.println(Dog.getName());
    }
    // main method
    public static void main(String[] args) {
        Dog dog = new Dog("Tobi", "german shepherd" );

       dog.display();
    }

}
