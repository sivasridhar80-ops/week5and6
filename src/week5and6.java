
import java.util.Scanner;
public class week5and6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] values = new double[10];
        double total = 0.0;
        int index = 0;
        System.out.println("Enter numbers (up to 10). Enter 0 or negative number to stop:");
        while (true) {
            System.out.print("Enter value: ");
            double num = sc.nextDouble();
            if (num <= 0) {
                break;
            }
            if (index == 10) {
                System.out.println("Array is full! Stopping input");
                break;
            }
            values[index] = num;
            index++;
        }
        for (int i = 0; i < index; i++) {
            total += values[i];
        }
        System.out.println("\n Numbers Entered ");
        for (int i = 0; i < index; i++) {
            System.out.println(values[i]);
        }
        System.out.println("\nTotal = " + total);
        sc.close();
    }
}