package StudentDatabaseApplication;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Student {

    private String firstName;
    private String lastName;
    private int year;
    private int id;
    private List<String> courses;
    private double balance;
    private static Random random = new Random();

    public Student(String firstName, String lastName) {
        this(firstName, lastName, 1);
    }
    public Student(String firstName, String lastName, int year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.year = year;
        courses = new ArrayList<>();
        this.id = generateUniqueId();
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public int generateUniqueId() {
        int id = year *10000;
        id += random.nextInt(0, 9999);
        return id;
    }

    public List<String> getCourses() {
        return courses;
    }

    public void enroll(List<String> courses){
        String lastCourseAdded = "";
        for(String course:courses){
            lastCourseAdded = course;
            if(!enroll(course)) break;
        }
        if(!lastCourseAdded.equals(""))
            System.out.println("Failed to add all courses\n Last course added: "+lastCourseAdded);
    }

    public boolean enroll(String course) {
        //Pay tuition for the course
        double price = StudentDatabaseApp.COURSE_PRICE_MAP.get(course);
        if(payTuition(price)){
            this.courses.add(course);
            return true;
        }
        System.out.println("Balance = "+balance+" Cost = "+price);
        System.out.println("Insufficient funds to take course: "+ course);
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public void balanceTopUp(double balance) {
        this.balance += balance;
    }

    public boolean payTuition(double cost){
        if(cost>balance) return false;
        balance -= cost;
        return true;
    }

    @Override
    public String toString() {
        return """
                Id: %d
                Name: %s %s
                Year: %d
                Enrolled Courses: %s
                Current Balance: %.2f
                """.formatted(id, firstName, lastName, year, courses, balance);
    }
}
