import java.util.Scanner;

public class FIndSum {
    public static int Addition(int n1, int n2, int n3) {
        int sum = n1 + n2 + n3;
        return sum;
    }

    public static void main(String[] args) {
        Scanner get = new Scanner(System.in);
        System.out.println("Enter number1");
        int num1 = get.nextInt();
        System.out.println("Enter number2");
        int num2 = get.nextInt();
        System.out.println("Enter number3");
        int num3 = get.nextInt();

        int result = Addition(num1, num2, num3);
        System.out.println("The sum is: " + result);
    }
}

