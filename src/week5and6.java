
import java.util.Scanner;
public class week5and6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] table = new int[10];
        System.out.print("Enter a number to print its multiplication table: ");
        int num = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            table[i - 1] = num * i;
        }

        System.out.println("\n Multiplication Table of " + num);
        for (int i = 1; i <= 10; i++) {
            System.out.println(num + " * " + i + " = " + table[i - 1]);
        }
        sc.close();
    }
}