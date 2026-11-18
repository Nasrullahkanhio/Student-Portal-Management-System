
public class Student extends StudentDetails {
    

    private String rollNumber, password;

    private Attendance attendance;
    private Result result;

    // Constructor
    Student(String name, String rollNumber, String cnic,
            String dob, String password) {
        super(name, cnic, dob);

        this.rollNumber = rollNumber;

        this.password = password;

        attendance = new Attendance();
        result = new Result();
    }

    // Result Methods
    public void saveResult(double... marks) {
        result.saveResult(marks);
    }

    public boolean hasResult() {
        return result.hasResult();
    }

    public Result getResult() {
        return result;
    }

    // Student Information Getters
    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public String getCnic() {
        return cnic;
    }

    public String getDob() {
        return dob;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    // Attendance Methods
    public void showAttendance() {
        attendance.showAttendance(rollNumber);
    }

    public void showSemester2Attendance() {
        attendance.showSemester2Attendance();
    }
}
