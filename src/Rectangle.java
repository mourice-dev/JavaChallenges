//public class Rectangle {
//    int width;
//    int height;
//
//    public Rectangle(int width, int height){
//        this.width = width;
//        this.height = height;
//    }
//    // other method
//    public int Area(){
//       return  width*height;
//    }
//// main method
//    public static void main(String[] args) {
//        Rectangle Rg1 =  new Rectangle(2,3);
//        Rg1.Area();
////        Area(Rg1);
//        System.out.println( Rg1.Area());
//    }
//}
public class Rectangle {
    int width;
    int height;

    public Rectangle(int width, int height){
        this.width = width;
        this.height = height;
    }
    // other method
    public void  Area(){

        System.out.println(width*height);
    }
    // main method
    public static void main(String[] args) {
        Rectangle Rg1 =  new Rectangle(2,3);
        Rg1.Area();

    }
}
