import java.util.Scanner;

public class Task1_Print_Digits_of_Num {
    public static void main(String[] args) {
        System.out.print("Enter a number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        printDigits(num);
    }

    public static void printDigits(int num) {
        if (num < 10) {
            System.out.println(num);
        }
        else {
            printDigits(num / 10);
            System.out.println(num % 10);
        }
    }
}
