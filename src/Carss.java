public class Carss {
        String brand, model;
        int year;

        Carss(String brand, String model, int year){
            this.brand = brand;
            this.model = model;
            this.year = year;
        }

        void display(){
            System.out.println(brand+" "+model+" "+year);
        }
    }

    class Main {
        public static void main(String[] args){
            Carss c1 = new Carss("Toyota","Corolla",2020);
            Carss c2 = new Carss("BMW","X5",2023);
            c1.display();
            c2.display();
        }
    }

