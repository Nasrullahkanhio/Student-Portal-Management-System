
import java.util.Scanner;
import java.util.ArrayList;

public class Portal {

    Scanner input = new Scanner(System.in);
    ArrayList<Student> students = new ArrayList<>();

    void start() {
        while (true) {
            System.out.println(
                    "================================\n" +
                            "    WELCOME TO STUDENT PORTAL\n" +
                            "================================\n" +
                            "      UNIVERSITY OF SINDH\n" +
                            "         CS 1ST YEAR\n" +
                            "================================\n" +
                            "1. Login\n2. New Registration\n3. Exit");

            System.out.print("Choose Option: ");

            switch (input.nextInt()) {
                case 1 -> login();
                case 2 -> registration();
                case 3 -> {
                    return;
                }
                default -> System.out.println("Invalid Option!");
            }
        }
    }

    void registration() {
        input.nextLine();

        System.out.println(
                "\n================================\n        NEW REGISTRATION\n================================");

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.println("Use Format: 2k26/csm/87...");
        System.out.print("Enter Roll Number: ");
        String roll = input.nextLine();

        if (!roll.matches("2k\\d{2}/csm/\\d+")) {
            System.out.println("Invalid Roll Number!");
            return;
        }

        for (Student s : students)
            if (s.getRollNumber().equals(roll)) {
                System.out.println("Account Already Exists!");
                return;
            }

        System.out.println("Enter exactly 13 digits.(without dashes)");
        System.out.print("Enter CNIC: ");
        String cnic = input.nextLine();

        if (!cnic.matches("\\d{13}")) {
            System.out.println("Invalid CNIC! Enter exactly 13 digits.");
            return;
        }

        System.out.print("Enter Date Of Birth(...Please write in 02-03-2007...): ");
        String dob = input.nextLine();

        System.out.println("Enter exactly 8 digits");
        System.out.print("Create Password: ");
        String pass = input.nextLine();

        if (!pass.matches("\\d{8}")) {
            System.out.println("Invalid Password!");
            return;
        }

        if (name.isEmpty() || dob.isEmpty() || cnic.isEmpty() || pass.isEmpty() || roll.isEmpty()) {
            System.out.println("Please Fill All Fields!");
            return;
        }

        Student s = new Student(name, roll, cnic, dob, pass);
        students.add(s);

        System.out.println(
                "\n================================\n   REGISTRATION COMPLETED!\n================================");
        
    }
// We had use getter methoods in Student java to return the saved value by calling them ;
    void personalInfo(Student s) {
        System.out.println("Name: " + s.getName() +
                "\nRoll Number: " + s.getRollNumber() +
                "\nCNIC: " + s.getCnic() +

                "\nDate Of Birth: " + s.getDob());
    }

    void login() {
        input.nextLine();

        System.out.println(
                "\n================================\n          STUDENT LOGIN\n================================");

        System.out.print("Enter Roll Number: ");
        String roll = input.nextLine();

        System.out.print("Enter Password: ");
        String pass = input.nextLine();

        for (Student s : students) {
            if (s.getRollNumber().equals(roll)) {
              // Here we are calling the CheckPassword methood by giving argument 'pass':
              // Student class variables are private so we cannot access portal class directly like (s.password);
                if (s.checkPassword(pass)) {
                    System.out.println("\nLogin Successful!");
                    dashboard(s);
                } else {
                    System.out.println("Incorrect Password!");
                }
                return;
            }
        }

        System.out.println("Account Not Found! Please Register First.");
    }

    void dashboard(Student s) {
        int choice, sem;

        do {
            System.out.println(
                    "\n================================\n       STUDENT DASHBOARD\n================================\n" +
                            "Welcome " + s.getName() +
                            "\n\nPlease Select One Option:\n1. Personal Information\n2. Attendance\n3. Result\n4. Exit");

            System.out.print("Choose Option: ");
            choice = input.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("\n===== PERSONAL INFORMATION =====");
                    personalInfo(s);
                }
                case 2 -> {
                    do {
                        System.out.println(
                                "\n===== ATTENDANCE MENU =====\n1. Semester 1\n2. Semester 2\n3. Back to Dashboard");
                        System.out.print("Choose Semester: ");
                        sem = input.nextInt();

                        switch (sem) {
                            case 1 -> s.showAttendance();
                            case 2 -> s.showSemester2Attendance();
                            case 3 -> {
                            }
                            default -> System.out.println("Invalid Option!");
                        }
                    } while (sem != 3);
                }
                case 3 -> result(s);
                case 4 -> System.out.println("Logging Out...");
                default -> System.out.println("Invalid Option!");
            }
        } while (choice != 4);
    }

    void result(Student s) {

        System.out.println(
                "\n================================\n         RESULT SECTION\n================================\n1. Semester 1 Result\n2. Semester 2 Result\n3. Back");

        System.out.print("Choose Option: ");
        int choice = input.nextInt();

        if (choice == 1)
            semester1(s);
        else if (choice == 2)
            s.getResult().showSemester2();
        else if (choice != 3)
            System.out.println("Invalid Option!");
    }

    void semester1(Student s) {

        double[] marks = new double[10];

        String[] subjects = {
                "Programming Fundamentals: ", "PF Lab: ",
                "Mathematics-I: ", "Digital Art: ",
                "Functional English: ", "Financial Accounting: ",
                "Holy Quran: ", "Pakistan Studies: ",
                "AICT: ", "AICT Lab: "
        };

        System.out.println("\n===== SEMESTER 1 RESULT =====");

        for (int i = 0; i < 10; i++) {
            System.out.print(subjects[i]);
            marks[i] = input.nextDouble();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Marks!");
                return;
            }
        }

        s.saveResult(marks);
        s.getResult().showSemester1(s.getName(), s.getRollNumber());
    }

}
