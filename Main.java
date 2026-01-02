/*
Student Management System

A console-based Java application that performs basic CRUD operations
on Student data using Core Java and OOP principles.

Operations:
1. Add a Student
   - Take student details as input
   - Create a Student object
   - Store it inside an ArrayList

2. View Student List
   - Iterate through the ArrayList
   - Display each student using toString()

3. Update a Student by ID
   - Take student ID as input
   - Search the ArrayList for matching ID
   - If found, update fields using setter methods
   - If not found, display appropriate message

4. Delete a Student by ID
   - Take student ID as input
   - Iterate through the ArrayList
   - Remove the matching Student object
   - Confirm deletion or show error if ID not found

Approach:
- Used ArrayList<Student> for dynamic in-memory storage
- Menu-driven program implemented using while loop
- User choices handled using switch-case
- Demonstrates OOP concepts: Encapsulation, Abstraction
*/

package StudentManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            if (choice == 5) {
                System.out.println("Exiting Student Management System. Goodbye!");
                break;
            }

            switch (choice) {

                // ---------------- ADD STUDENT ----------------
                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Student Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Student Course: ");
                    String course = scanner.nextLine();

                    Student student = new Student(id, name, age, course);
                    students.add(student);

                    System.out.println("Student added successfully!");
                    break;

                // ---------------- VIEW STUDENTS ----------------
                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students found.");
                    } else {
                        System.out.println("---- Student List ----");
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                // ---------------- UPDATE STUDENT ----------------
                case 3:
                    System.out.print("Enter Student ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    boolean updated = false;

                    // Loop through the list to find matching student ID
                    for (Student s : students) {
                        if (s.getId() == updateId) {

                            // Update fields using setter methods
                            System.out.print("Enter New Name: ");
                            s.setName(scanner.nextLine());

                            System.out.print("Enter New Age: ");
                            s.setAge(scanner.nextInt());
                            scanner.nextLine();

                            System.out.print("Enter New Course: ");
                            s.setCourse(scanner.nextLine());

                            updated = true;
                            break; // stop loop once student is updated
                        }
                    }

                    if (updated) System.out.println("Student updated successfully!");
                    else System.out.println("Student ID not found.");
                    break;

                // ---------------- DELETE STUDENT ----------------
                case 4:
                    System.out.print("Enter Student ID to delete: ");
                    int deleteId = scanner.nextInt();

                    boolean deleted = false;

                    // Iterate using index to safely remove element from ArrayList
                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getId() == deleteId) {
                            students.remove(i); // remove student if ID matches
                            deleted = true;
                            break;
                        }
                    }

                    if (deleted) System.out.println("Student deleted successfully!");
                    else System.out.println("Student ID not found.");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    // ---------------- MENU METHOD ----------------
    private static void showMenu() {
        System.out.println("----- Student Management System -----");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }
}

// ---------------- STUDENT CLASS ----------------
class Student {

    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getCourse() {
        return course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // Important for clean display
    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Course: " + course;
    }
}
