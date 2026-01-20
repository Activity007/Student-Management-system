import java.util.HashMap;
import java.util.Map;

public class StudentManager {
    private Map<String, Student> students = new HashMap<>();

    public void addStudent(String id, String name){
        if (students.containsKey(id)){
            System.out.println("Student ID already exits! ");
            return;
        }
        students.put(id,new Student(id,name));
        System.out.println("Student added successfully! ");
    }
    public void addGrade(String id, String subject,double grade){
        Student s = students.get(id);
        if (s==null){
            System.out.println("Student is not found! ");
            return;
        }
        s.addGrade(subject, grade);
        System.out.println("Grade added ");
    }
    public void viewReport(String id){
        Student s = students.get(id);
        if (s==null){
            System.out.println("Student is not found ! ");
            return;
        }
        System.out.println("Student Report");
        System.out.println("Student ID : "+ s.getId());
        System.out.println("Student Name : "+s.getName());

        for (Map.Entry<String, Double> e: s.getGrades().entrySet()){
            System.out.println(e.getKey() + ": " + e.getValue());
        }
        System.out.printf("Average : %.2f%n ",s.calculateAverage());
    }
    public void topPerformer(String subject){
        Student top = null;
        double max = -1;

        for (Student s : students.values()){
            Double grade = s.getGrades().get(subject);
            if (grade !=null && grade>max){
                max = grade;
                top = s;
            }
        }
        if (top == null){
            System.out.println("NO Data for subject !");
        }else {
            System.out.println("Top Performer: "+top.getName()+ "("+max+")");
        }
    }
    public void classStatistics() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (Student s : students.values()) {
            double avg = s.calculateAverage();
            highest = Math.max(highest, avg);
            lowest = Math.min(lowest, avg);
        }

        System.out.println("Total Students: " + students.size());
        System.out.println("Highest Average: " + highest);
        System.out.println("Lowest Average: " + lowest);
    }
    public void belowThreshold(double pass) {
        System.out.println("Students below " + pass);
        for (Student s : students.values()) {
            if (s.calculateAverage() < pass) {
                System.out.println(s.getName() + " (" + s.calculateAverage() + ")");
            }
        }
    }
    public void displayTable() {
        System.out.printf("%-10s %-15s %-10s%n", "ID", "Name", "Average");
        for (Student s : students.values()) {
            System.out.printf("%-10s %-15s %-10.2f%n",
                    s.getId(), s.getName(), s.calculateAverage());
        }
    }

}
