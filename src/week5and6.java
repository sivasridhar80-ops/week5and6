
import java.util.Scanner;

public class week5and6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[] salary = new double[10];
        double[] service = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        System.out.println("Enter salary and years of service for 10 employees:");
        for (int i = 0; i < 10; i++) {
            System.out.print("\nEmployee " + (i + 1) + " salary: ");
            salary[i] = sc.nextDouble();
            System.out.print("Years of service: ");
            service[i] = sc.nextDouble();
            if (salary[i] <= 0 || service[i] < 0) {
                System.out.println("Invalid input! Enter again.");
                i--;
            }
        }
        for (int i = 0; i < 10; i++) {

            if (service[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }

            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }
        System.out.println("\n Company Salary Summary (Zara)");
        System.out.println("Total old salary payout: " + totalOldSalary);
        System.out.println("Total bonus payout: " + totalBonus);
        System.out.println("Total new salary payout: " + totalNewSalary);

        sc.close();
    }
}