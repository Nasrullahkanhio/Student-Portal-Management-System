
import java.util.Random;

public class Attendance {

    private int[] semester1 = new int[4];
    private int[] semester2 = new int[4];

    private String[] subjects = {
        "Java", "Mathematics", "DLD", "English"
    };

    public Attendance() {
        Random random = new Random();

        for (int i = 0; i < 4; i++) {
            semester1[i] = random.nextInt(11) + 10;
            semester2[i] = random.nextInt(11) + 10;
        }
    }

    public void showAttendance(String rollNumber) {
        System.out.println("\n===== ATTENDANCE RECORD =====");
        System.out.println("Roll Number: " + rollNumber);
        displayAttendance(semester1);
    }

    //  improved by Sooraj
    public void showSemester2Attendance() {
        System.out.println("\n===== SEMESTER 2 ATTENDANCE =====");
        displayAttendance(semester2);
    }

    private void displayAttendance(int[] attendance) {
        int total = 0;

        for (int i = 0; i < attendance.length; i++) {
            System.out.println(subjects[i] + ": " + attendance[i] + "/20");
            total += attendance[i];
        }

        System.out.printf("Cumulative Attendance: %.2f%%\n",
                total * 100.0 / 80);
    }
}
