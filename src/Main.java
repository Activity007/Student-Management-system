import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        do {
            System.out.println("\n--- Student Grade Management ---");
            System.out.println("1. Add student");
            System.out.println("2. Add/update grade");
            System.out.println("3. View student report");
            System.out.println("4. Top performer by subject");
            System.out.println("5. Class statistics");
            System.out.println("6. Students below pass mark");
            System.out.println("7. Display table");
            System.out.println("0. Exit");
            System.out.println("-----------------------------------");
            System.out.print("Choose: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    manager.addStudent(id, name);
                    break;

                case 2:
                    System.out.print("Student ID: ");
                    id = scanner.nextLine();
                    System.out.print("Subject: ");
                    String subject = scanner.nextLine();
                    System.out.print("Grade: ");
                    double grade = scanner.nextDouble();
                    manager.addGrade(id, subject, grade);
                    break;

                case 3:
                    System.out.print("Student ID: ");
                    id = scanner.nextLine();
                    manager.viewReport(id);
                    break;

                case 4:
                    System.out.print("Subject: ");
                    subject = scanner.nextLine();
                    manager.topPerformer(subject);
                    break;

                case 5:
                    manager.classStatistics();
                    break;

                case 6:
                    System.out.print("Passing mark: ");
                    double pass = scanner.nextDouble();
                    manager.belowThreshold(pass);
                    break;

                case 7:
                    manager.displayTable();
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);

        scanner.close();
    }
}