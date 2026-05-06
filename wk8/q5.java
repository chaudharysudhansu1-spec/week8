package wk8;

import java.io.*;
import java.util.*;

class Student {
    String firstName, lastName, address, contactNumber, semester;

    Student(String firstName, String lastName, String address,
            String contactNumber, String semester) {
        this.firstName     = firstName;
        this.lastName      = lastName;
        this.address       = address;
        this.contactNumber = contactNumber;
        this.semester      = semester;
    }

    String toCsvRow() {
        return firstName + "," + lastName + "," +
               address + "," + contactNumber + "," + semester;
    }
}

public class q5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        System.out.print("How many students? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= count; i++) {
            System.out.println("\n--- Student " + i + " ---");
            System.out.print("First name:      "); String fn = scanner.nextLine();
            System.out.print("Last name:       "); String ln = scanner.nextLine();
            System.out.print("Address:         "); String ad = scanner.nextLine();
            System.out.print("Contact number:  "); String cn = scanner.nextLine();
            System.out.print("Semester:        "); String sm = scanner.nextLine();
            students.add(new Student(fn, ln, ad, cn, sm));
        }

        String csvFile = "students.csv";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(csvFile))) {
            writer.write("FIRST_NAME,LAST_NAME,ADDRESS,CONTACT_NUMBER,SEMESTER");
            writer.newLine();

            for (Student s : students) {
                writer.write(s.toCsvRow());
                writer.newLine();
            }

            System.out.println("\nData saved to students.csv");

        } catch (IOException e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }

        scanner.close();
    }
}

