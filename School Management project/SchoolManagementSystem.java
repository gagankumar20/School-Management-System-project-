package Desktop;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class SchoolManagementSystem {
    private List<Student> students;
    private List<Teacher> teachers;

    public SchoolManagementSystem() {
        students = new ArrayList<>();
        teachers = new ArrayList<>();
    }

    public void addStudent(String admissionNumber, String phoneNumber, String address, String className, int age, String dob) {
        Student student = new Student(admissionNumber, phoneNumber, address, className, age, dob);
        students.add(student);
    }

    public void deleteStudent(String admissionNumber) {
        for (Student student : students) {
            if (student.getAdmissionNumber().equals(admissionNumber)) {
                students.remove(student);
                break;
            }
        }
    }

    public void addTeacher(String name, String phoneNumber, String address, String subject) {
        Teacher teacher = new Teacher(name, phoneNumber, address, subject);
        teachers.add(teacher);
    }

    public void deleteTeacher(String name) {
        for (Teacher teacher : teachers) {
            if (teacher.getName().equals(name)) {
                teachers.remove(teacher);
                break;
            }
        }
    }

    public void printAllStudents() {
        System.out.println("Registered Students:");
        for (Student student : students) {
            System.out.println("Admission Number: " + student.getAdmissionNumber());
            System.out.println("Phone Number: " + student.getPhoneNumber());
            System.out.println("Address: " + student.getAddress());
            System.out.println("Class Name: " + student.getClassName());
            System.out.println("Age: " + student.getAge());
            System.out.println("Date of Birth: " + student.getDob());
            System.out.println();
        }
    }

    public void printAllTeachers() {
        System.out.println("Registered Teachers:");
        for (Teacher teacher : teachers) {
            System.out.println("Name: " + teacher.getName());
            System.out.println("Phone Number: " + teacher.getPhoneNumber());
            System.out.println("Address: " + teacher.getAddress());
            System.out.println("Subject: " + teacher.getSubject());
            System.out.println();
        }
    }

    public int getTotalStudents() {
        return students.size();
    }

    public int getTotalTeachers() {
        return teachers.size();
    }

    // Other methods for managing the school system...

    public  static void  clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Student class
    private class Student {
        private String admissionNumber;
        private String phoneNumber;
        private String address;
        private String className;
        private int age;
        private String dob;

        public Student(String admissionNumber, String phoneNumber, String address, String className, int age, String dob) {
            this.admissionNumber = admissionNumber;
            this.phoneNumber = phoneNumber;
            this.address = address;
            this.className = className;
            this.age = age;
            this.dob = dob;
        }

        public String getAdmissionNumber() {
            return admissionNumber;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public String getAddress() {
            return address;
        }

        public String getClassName() {
            return className;
        }

        public int getAge() {
            return age;
        }

        public String getDob() {
            return dob;
        }

        // Other getter and setter methods for Student class...
    }

    // Teacher class
    private class Teacher {
        private String name;
        private String phoneNumber;
        private String address;
        private String subject;

        public Teacher(String name, String phoneNumber, String address, String subject) {
            this.name = name;
            this.phoneNumber = phoneNumber;
            this.address = address;
            this.subject = subject;
        }

        public String getName() {
            return name;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public String getAddress() {
            return address;
        }

        public String getSubject() {
            return subject;
        }

        // Other getter and setter methods for Teacher class...
    }

    public static void main(java.lang.String[] args) {
        // Create an instance of SchoolManagementSystem
        SchoolManagementSystem school = new SchoolManagementSystem();

        // Add students
        school.addStudent("A001", "1234567890", "123 Main St", "Class 1", 10, "2000-01-01");
        school.addStudent("A002", "0987654321", "456 Elm St", "Class 2", 11, "2001-02-02");

        // Add teachers
        school.addTeacher("John Doe", "9876543210", "789 Oak St", "Math");
        school.addTeacher("Jane Smith", "0123456789", "321 Pine St", "Science");

        // Perform operations on the school system based on user input
        Scanner scanner = new Scanner(System.in);
        int choice = 0;

        while (choice != 9) {
            System.out.println("School Management System");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Add Teacher");
            System.out.println("4. Delete Teacher");
            System.out.println("5. Print All Students");
            System.out.println("6. Print All Teachers");
            System.out.println("7. Total number of students");
            System.out.println("8. Total number of teachers");
            System.out.println("9. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character

            switch (choice) {
                case 1:
                    
                    clearConsole();
                    System.out.print("Enter admission number: ");
                    String admissionNumber = scanner.nextLine();
                    System.out.print("Enter phone number: ");
                    String phoneNumber = scanner.nextLine();
                    System.out.print("Enter address: ");
                    String address = scanner.nextLine();
                    System.out.print("Enter class name: ");
                    String className = scanner.nextLine();
                    System.out.print("Enter age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character
                    System.out.print("Enter date of birth (YYYY-MM-DD): ");
                    String dob = scanner.nextLine();
                    school.addStudent(admissionNumber, phoneNumber, address, className, age, dob);
                    System.out.println("Student added successfully!");
                    break;
                case 2:
                clearConsole();
                    System.out.print("Enter admission number of the student to delete: ");
                    String admissionNumberToDelete = scanner.nextLine();
                    school.deleteStudent(admissionNumberToDelete);
                    System.out.println("Student deleted successfully!");
                    break;
                case 3:
                clearConsole();
                    System.out.print("Enter teacher name: ");
                    String teacherName = scanner.nextLine();
                    System.out.print("Enter teacher phone number: ");
                    String teacherPhoneNumber = scanner.nextLine();
                    System.out.print("Enter teacher address: ");
                    String teacherAddress = scanner.nextLine();
                    System.out.print("Enter teacher subject: ");
                    String teacherSubject = scanner.nextLine();
                    school.addTeacher(teacherName, teacherPhoneNumber, teacherAddress, teacherSubject);
                    System.out.println("Teacher added successfully!");
                    break;
                case 4:
                clearConsole();
                    System.out.print("Enter teacher name to delete: ");
                    String teacherNameToDelete = scanner.nextLine();
                    school.deleteTeacher(teacherNameToDelete);
                    System.out.println("Teacher deleted successfully!");
                    break;
                case 5:
                clearConsole();
                    school.printAllStudents();
                    break;
                case 6:
                clearConsole();
                    school.printAllTeachers();
                    break;
                case 7:
                clearConsole();
                    System.out.println("Total number of students: " + school.getTotalStudents());
                    break;
                case 8:
                clearConsole();
                    System.out.println("Total number of teachers: " + school.getTotalTeachers());
                    break;
                case 9:
                clearConsole();
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
            System.out.println();
        }
        
        System.out.println("Total number of students: " + school.getTotalStudents());
        System.out.println("Total number of teachers: " + school.getTotalTeachers());
    }
}
