package in.rj.grade;

public class GradeCalculator {

    public static double calculateAverage(int index) {
        double sum = 0;
        for (int i = 0; i < StudentData.TOTAL_SUB; i++) {
            sum += StudentData.marks[index][i];
        }
        return sum / StudentData.TOTAL_SUB;
    }
}