
import java.util.Scanner;
public class week5and6{
        public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            arr[i] = sc.nextInt();
        }

        System.out.println("\n Number Analysis");
        for (int n : arr) {
            if (n > 0) {
                if (n % 2 == 0) {
                    System.out.println(n + " is positive and even.");
                } else {
                    System.out.println(n + " is positive and odd.");
                }
            }
            else if (n < 0) {
                System.out.println(n + " is negative.");
            }
            else {
                System.out.println(n + " is zero.");
            }
        }
        System.out.println("\n Comparison of First and Last Element ");
        int first = arr[0];
        int last = arr[arr.length - 1];

        if (first == last) {
            System.out.println("First and last elements are equal.");
        } else if (first > last) {
            System.out.println("First element is greater than the last.");
        } else {
            System.out.println("First element is less than the last.");
        }

        sc.close();
    }
}