package StudentDatabaseApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class StudentDatabaseApp {

    public static final Map<String, Double> COURSE_PRICE_MAP = Map.of(
            "History 101", 660.00,
            "Mathematics 101", 750.00,
            "English 101", 240.00,
            "Chemistry 101", 400.00,
            "Computer Science 101", 890.00
    );
    private static Scanner scanner = new Scanner(System.in);
    private static List<Student> studentList = new ArrayList<>();

    public static void main(String[] args) {
        System.out.print("Enter number of students to enroll: ");
        int count = Integer.parseInt(scanner.nextLine());
        for(int i=0;i<count;i++){
            System.out.println("Enter student info");
            System.out.print("Enter student name: ");
            String fullName = scanner.nextLine();
            String[] name = fullName.split(" ");
            System.out.print("Enter student's current year: ");
            int year = Integer.parseInt(scanner.nextLine());
            studentList.add(new Student(name[0], name[1], year));
        }
        for(Student s:studentList){
            s.balanceTopUp(10000);
            s.enroll("History 101");
            s.enroll("English 101");
        }
        studentList.get(0).enroll("Computer Science 101");

        System.out.println(studentList);
    }
}