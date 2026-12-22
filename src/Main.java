import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit\n");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();


        switch (choice) {
            case 1:
                System.out.print("Enter student name: ");
                sc.nextLine();
                String name = sc.nextLine();

                System.out.print("Enter age: ");
                int age = sc.nextInt();

                while (age < 1 || age > 100) {
                    System.out.println("Invalid age! Enter age between 1 and 100.");
                    System.out.print("Enter age: ");
                    age = sc.nextInt();
                }

                System.out.print("Enter marks: ");
                int marks = sc.nextInt();

                while (marks < 0 || marks > 100){
                    System.out.println("Invalid marks! Enter marks between 0 and 100.");
                    System.out.print("Enter marks: ");
                    marks = sc.nextInt();
                }

                sc.nextLine();

                String email = getValidEmail(sc);
                
                Student s = new Student(0, name, age, marks, email);

                while(!dao.addStudent(s)) {
                    email = getValidEmail(sc);
                    s = new Student(0, name, age, marks, email);
                }

                break;

            case 2:
                dao.displayStudents();
                break;

            case 3:
                System.out.print("Enter student ID: ");
                int id = sc.nextInt();

                System.out.print("Enter new marks: ");
                int newMarks = sc.nextInt();

                while (newMarks < 0 || newMarks > 100) {
                    System.out.println("Invalid marks! Enter marks between 0 and 100.");
                    System.out.print("Enter new marks: ");
                    newMarks = sc.nextInt();
                }

                dao.updateStudent(id, newMarks);
                break;

            case 4:
                System.out.print("Enter student ID to delete: ");
                int deleteId = sc.nextInt();

                dao.deleteStudent(deleteId);
                break;
             
            case 5:
                System.out.println("Exiting Student Management System...");
                break;
        
            default:
                System.out.println("Invalid choice!");
                break;
        }
            
        } while (choice != 5);
        
        System.out.println();
        sc.close();
                            
    }

    static String getValidEmail(Scanner sc) {
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        while (!email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {

            System.out.println("Invalid email! Please enter a valid email.");
            System.out.print("Enter email: ");
            email = sc.nextLine();
        }

        return email;
    }
}
