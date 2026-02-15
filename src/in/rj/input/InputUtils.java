package in.rj.input;

import java.util.Scanner;

public class InputUtils {

    public static int getValid(int min, int max, Scanner sc) {
        while (true) {
            try {
                int val = sc.nextInt();
                sc.nextLine();
                if (val >= min && val <= max) return val;
            } catch (Exception e) {
                sc.nextLine();
            }
            System.out.print("Enter valid choice: ");
        }
    }

    public static double getValidMark(Scanner sc, String subject) {
        while (true) {
            try {
                System.out.print(subject + ": ");
                double m = sc.nextDouble();
                sc.nextLine();
                if (m >= 0 && m <= 100) return m;
            } catch (Exception e) {
                sc.nextLine();
            }
            System.out.println("Invalid marks! Enter 0–100.");
        }
    }
}