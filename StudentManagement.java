
import java.util.Scanner;

class Student {
    int id;
    String name;
    int marks;
    INT A,B;
}

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[5];
        int count = 0;
        int choice;

        do {
            System.out.println("\n1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (count < 5) {
                        students[count] = new Student();

                        System.out.print("Enter ID: ");
                        students[count].id = sc.nextInt();

                        sc.nextLine(); // clear buffer

                        System.out.print("Enter Name: ");
                        students[count].name = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        students[count].marks = sc.nextInt();

                        count++;
                        System.out.println("Student Added Successfully!");
                    } else {
                        System.out.println("Storage Full!");
                    }
                    break;

                case 2:
                    System.out.println("\nStudent List:");
                    for (int i = 0; i < count; i++) {
                        System.out.println("ID: " + students[i].id);
                        System.out.println("Name: " + students[i].name);
                        System.out.println("Marks: " + students[i].marks);
                        System.out.println("-------------------");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to Search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].id == searchId) {
                            System.out.println("Student Found!");
                            System.out.println("Name: " + students[i].name);
                            System.out.println("Marks: " + students[i].marks);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
