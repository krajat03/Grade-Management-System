package in.rj.grade;

import java.util.Scanner;
import in.rj.input.*;

public class StudentData {

    public static final int MAX_STUD = 100;
    public static final int TOTAL_SUB = 5;

    public static String[] names;
    public static double[][] marks;
    public static int count;

    public static void initialize() {
        names = new String[MAX_STUD];
        marks = new double[MAX_STUD][TOTAL_SUB];
        count = 0;
    }

    public static void addStudent(Scanner scanner) {
    	
        if (count >= MAX_STUD) {
            System.out.println("Maximum student limit reached!");
            return;
        }

        System.out.print("Enter Student Name: ");
        names[count] = scanner.nextLine();

        String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};
        System.out.println("\nEnter marks for 5 subjects (out of 100): ");
        for (int i = 0; i < TOTAL_SUB; i++) {
            marks[count][i] = InputUtils.getValidMark(scanner, subjects[i]);
        }

        count++;
        System.out.println("Student added successfully!");
    }
}