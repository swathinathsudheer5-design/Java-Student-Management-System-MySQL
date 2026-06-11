import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Marks");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    students.add(new Student(roll, name, marks));

                    System.out.println("Student Added Successfully!");
                    break;

                case 2:

                    if(students.isEmpty()) {
                        System.out.println("No students found!");
                    } else {
                        for(Student s : students) {
                            s.display();
                        }
                    }

                    break;

                case 3:

                    System.out.print("Enter Roll No to Search: ");
                    int searchRoll = sc.nextInt();

                    boolean found = false;

                    for(Student s : students) {

                        if(s.rollNo == searchRoll) {

                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if(!found) {
                        System.out.println("Student Not Found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Roll No to Delete: ");
                    int deleteRoll = sc.nextInt();

                    boolean deleted = false;

                    for(int i = 0; i < students.size(); i++) {

                        if(students.get(i).rollNo == deleteRoll) {

                            students.remove(i);

                            System.out.println("Student Deleted Successfully!");

                            deleted = true;

                            break;
                        }
                    }

                    if(!deleted) {
                        System.out.println("Student Not Found!");
                    }

                    break;

                case 5:

                    System.out.print("Enter Roll No to Update: ");
                    int updateRoll = sc.nextInt();

                    boolean updated = false;

                    for(Student s : students) {

                        if(s.rollNo == updateRoll) {

                            System.out.print("Enter New Marks: ");
                            int newMarks = sc.nextInt();

                            s.marks = newMarks;

                            System.out.println("Marks Updated Successfully!");

                            updated = true;

                            break;
                        }
                    }

                    if(!updated) {
                        System.out.println("Student Not Found!");
                    }

                    break;

                case 6:

                    System.out.println("Exiting...");
                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while(choice != 6);

        sc.close();
    }
}