
import java.util.Scanner;
public class week5and6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int temp = Math.abs(number); //-ve no
        int maxDigits = 10;
        int[] digits = new int[maxDigits];
        int index = 0;
        while (temp != 0) {
            if (index == maxDigits) {
                break;
            }
            digits[index] = temp % 10;
            temp = temp / 10;
            index++;
        }

        int[] frequency = new int[10];
        for (int i = 0; i < index; i++) {
            int digit = digits[i];
            frequency[digit]++;
        }

        for (int i = 0; i < 10; i++) {
            if (frequency[i] > 0) {
                System.out.println("Digit " + i + " appears " + frequency[i] + " time(s)");
            }
        }
        sc.close();
    }
}