import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    double marks = sc.nextDouble();

                    Student s = new Student(id, name, marks);

                    students.add(s);

                    System.out.println("Student Added Successfully!");

                    break;

                case 2:

                    if (students.isEmpty()) {

                        System.out.println("No Students Found.");

                    } else {

                        for (Student st : students) {

                            st.display();

                        }

                    }

                    break;

                case 3:

                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student st : students) {

                        if (st.getId() == searchId) {

                            st.display();
                            found = true;
                            break;

                        }

                    }

                    if (!found) {

                        System.out.println("Student Not Found.");

                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to Update: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    found = false;

                    for (Student st : students) {

                        if (st.getId() == updateId) {

                            System.out.print("Enter New Name: ");
                            String newName = sc.nextLine();

                            System.out.print("Enter New Marks: ");
                            double newMarks = sc.nextDouble();

                            st.setName(newName);
                            st.setMarks(newMarks);

                            System.out.println("Student Updated Successfully.");

                            found = true;

                            break;

                        }

                    }

                    if (!found) {

                        System.out.println("Student Not Found.");

                    }

                    break;

                case 5:

                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    found = false;

                    Iterator<Student> iterator = students.iterator();

                    while (iterator.hasNext()) {

                        Student st = iterator.next();

                        if (st.getId() == deleteId) {

                            iterator.remove();

                            System.out.println("Student Deleted Successfully.");

                            found = true;

                            break;

                        }

                    }

                    if (!found) {

                        System.out.println("Student Not Found.");

                    }

                    break;

                case 6:

                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice!");
                    break;
            }

        }

    }
}