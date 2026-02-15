package in.rj.frame;

import in.rj.grade.*;
import java.util.Scanner;
import in.rj.input.*;

public class GradeManagementSystem {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        StudentData.initialize();

        boolean running = true;
        while (running) {
            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student Marks");
            System.out.println("2. View All Students");
            System.out.println("3. Calculate Averages");
            System.out.println("4. Find Top Performers");
            System.out.println("5. Generate Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = InputUtils.getValid(1, 6, scanner);

            switch (choice) {
                case 1 -> StudentData.addStudent(scanner);
                case 2 -> ReportGenerator.viewAllStudents();
                case 3 -> ReportGenerator.showAverages();
                case 4 -> ReportGenerator.topPerformers();
                case 5 -> ReportGenerator.generateReport();
                case 6 -> {
                    running = false;
                    System.out.println("Thank you for using Grade Management System!");
                }
            }
        }
    }
}