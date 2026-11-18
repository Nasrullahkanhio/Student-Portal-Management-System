
public class Result {

    private double[] marks = new double[10];
    private boolean submitted = false;

    private String[] subjects = {
        "Programming Fundamentals", "PF Lab", "Mathematics-I",
        "Digital Art", "Functional English", "Financial Accounting",
        "Holy Quran", "Pakistan Studies", "AICT", "AICT Lab"
    };

    private int[] credits = {3, 1, 0, 2, 3, 2, 1, 2, 2, 1};

    public void saveResult(double... marks) {
        this.marks = marks.clone();
        submitted = true;
    }

    public boolean hasResult() {
        return submitted;
    }

    private double getGradePoint(double mark) {
        if (mark >= 85) return 4.0;
        if (mark >= 80) return 3.6;
        if (mark >= 75) return 3.2;
        if (mark >= 70) return 2.8;
        if (mark >= 65) return 2.4;
        if (mark >= 60) return 2.0;
        if (mark >= 55) return 1.5;
        if (mark >= 50) return 1.0;
        return 0.0;
    }

    public void showSemester1(String name, String roll) {

        double total = 0, totalQP = 0;

        System.out.println("\nAll Subject Marks Entered Successfully!");

        System.out.println("\n                  SEMESTER 1 MARKSHEET");
        System.out.println("ENTER THE OBTAINED MARKS:");
        System.out.println("--------------------------------------------------------------");
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + roll);
        System.out.println("--------------------------------------------------------------");

        System.out.printf("%-28s %-10s %-12s %-10s%n",
                "SUBJECT", "MARKS", "GRADE POINT", "QP");

        System.out.println("--------------------------------------------------------------");

        for (int i = 0; i < marks.length; i++) {

            double gp = getGradePoint(marks[i]);
            double qp = gp * credits[i];

            total += marks[i];
            totalQP += qp;

            System.out.printf("%-28s %-10.1f %-12.1f %-10.2f%n",
                    subjects[i], marks[i], gp, qp);
        }

        double gpa = totalQP / 17.0;
        double percentage = total / 1000 * 100;

        System.out.println("--------------------------------------------------------------");
        System.out.printf("Total Quality Points: %.2f%n", totalQP);
        System.out.printf("Total Credit Hours:   %d%n", 17);
        System.out.printf("Semester GPA:         %.2f%n", gpa);
        System.out.println("==============================================================");

        System.out.println("\n===== YOUR PERFORMANCE =====");

        if (gpa >= 3.5) System.out.println(" University topper !");
        else if (gpa >= 3.0) System.out.println(" Excellent Sain");
        else if (gpa >= 2.5) System.out.println(" Not bad! Keep improving!");
        else if (gpa >= 2.0) System.out.println(" GPA ko thori motivation chahiye!");
        else System.out.println(" Parh Parh Ada!");

        System.out.println("\n===== RESULT SUMMARY =====");
        System.out.println("Total Marks: " + total + "/1000");
        System.out.printf("Percentage: %.2f%%\n", percentage);
    }

    public void showSemester2() {
        System.out.println("\n================================");
        System.out.println("       SEMESTER 2 STATUS");
        System.out.println("================================");
        System.out.println("Exam Schedule: Second Week of December");
        System.out.println("Result Status: Awaiting Announcement");
        System.out.println("\nYour Semester 2 result is not available yet!");
        System.out.println("Please check again after official announcement.");
    }

    public double getPf() { return marks[0]; }
    public double getPfLab() { return marks[1]; }
    public double getMaths() { return marks[2]; }
    public double getDigitalArt() { return marks[3]; }
    public double getEnglish() { return marks[4]; }
    public double getAccounting() { return marks[5]; }
    public double getQuran() { return marks[6]; }
    public double getPakistanStudies() { return marks[7]; }
    public double getAict() { return marks[8]; }
    public double getAictLab() { return marks[9]; }
}
