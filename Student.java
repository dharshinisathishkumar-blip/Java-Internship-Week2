
import java.util.Scanner;

public class Student {

    int rollNo;
    String name;
    String department;
    int age;

    Student(int rollNo, String name, String department, int age) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("\n--- Student Information ---");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        Student s1 = new Student(rollNo, name, department, age);

        s1.displayInfo();

        sc.close();
    }
}

