package in.rj.grade;

public class ReportGenerator {

    public static void viewAllStudents() {
    	System.out.println("\n=== ALL STUDENTS ===");
        if (StudentData.count == 0) {
            System.out.println("No students found!");
            return;
        }

        System.out.printf("%-20s %-12s %-12s %-12s %-12s %-12s %-12s\n", 
                "Student Name", "Math", "Science", "English", "History", "Computer", "Average");
        System.out.println("-".repeat(100));
        
        for(int i = 0; i < StudentData.count; i++) {
            double average = GradeCalculator.calculateAverage(i);
            System.out.printf("%-20s %-12.2f %-12.2f %-12.2f %-12.2f %-12.2f %-12.2f\n", 
                            StudentData.names[i],
                            StudentData.marks[i][0], StudentData.marks[i][1], StudentData.marks[i][2],
                            StudentData.marks[i][3], StudentData.marks[i][4],
                            average);
        }
    }

    public static void showAverages() {
    	System.out.println("\n=== STUDENT AVERAGES ===");
        for (int i = 0; i < StudentData.count; i++) {
            double avg = GradeCalculator.calculateAverage(i);
            String grade = StudentGrade.getGrade(avg);
            System.out.printf("%-20s: Average = %.2f, Grade = %s\n", 
                    StudentData.names[i], avg, grade);
        }
    }
    
    public static void topPerformers() {
        if (StudentData.count == 0) {
            System.out.println("No students available!");
            return;
        }

        double[] avg = new double[StudentData.count];
        
        for (int i = 0; i < StudentData.count; i++) {
            avg[i] = GradeCalculator.calculateAverage(i);
        }

        System.out.println("\nTOP PERFORMERS ");

        for (int rank = 1; rank <= 3 && rank <= StudentData.count; rank++) {

            int maxIndex = -1;
            double maxAvg = -1;

            for (int i = 0; i < StudentData.count; i++) {
                if (avg[i] > maxAvg) {
                    maxAvg = avg[i];
                    maxIndex = i;
                }
            }

            if (maxIndex != -1) {   
                System.out.printf(
                    "%d. %s → Average: %.2f\n",
                    rank,
                    StudentData.names[maxIndex],
                    maxAvg
                );

                avg[maxIndex] = -1; 
            }
        }
    }

    public static void generateReport() {
    	if (StudentData.count == 0) {
            System.out.println("No students available!");
            return;
        }
    	System.out.println("\n=== PERFORMANCE REPORT ===");
    	System.out.println("Total Students: " + StudentData.count);
    	
    	double[] subAvg = new double[StudentData.TOTAL_SUB];
    	String[] subjects = {"Mathematics", "Science", "English", "History", "Computer"};
    	
    	
    	for (int i = 0; i < StudentData.TOTAL_SUB; i++) {
			double sum = 0;
			
			for (int j = 0; j < StudentData.count; j++) {
				sum += StudentData.marks[j][i];
			}
			
			subAvg[i] = sum / StudentData.count;
		}
    	
    	System.out.println("\nSUBJECT AVERAGES:");
    	for (int i = 0; i < subjects.length; i++) {
			System.out.printf("%-10s : %.2f\n", subjects[i], subAvg[i]);
		}
    	
    	topPerformers();
    	
    	int[] grade = new int[6];
    	
    	for (int i = 0; i < StudentData.count; i++) {
			double avg = GradeCalculator.calculateAverage(i);
			String g = StudentGrade.getGrade(avg);
			
			if (g.equals("A+")) grade[0]++;
	        else if (g.equals("A")) grade[1]++;
	        else if (g.equals("B")) grade[2]++;
	        else if (g.equals("C")) grade[3]++;
	        else if (g.equals("D")) grade[4]++;
	        else grade[5]++;
			
		}
    	
    	System.out.println("\nGRADE DISTRIBUTION:");
        System.out.println("A+ Grade: " + grade[0] + " students");
        System.out.println("A Grade: " + grade[1] + " students");
        System.out.println("B Grade: " + grade[2] + " students");
        System.out.println("C Grade: " + grade[3] + " students");
        System.out.println("D Grade: " + grade[4] + " students");
        System.out.println("F Grade: " + grade[5] + " students");
    }
}