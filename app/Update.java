package app;

import java.util.ArrayList;
import java.util.Scanner;

public class Update {
    public static void updatestudentbyId(Scanner sc, ArrayList<Student> allStud) {
        if (allStud.isEmpty()) {
            System.out.println("There is no student to update");
        }

        System.out.println("enter you id: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for (Student s : allStud) {
            if (s.getId() == id) {
                System.out.print("Enter new name: ");
                String newName = sc.nextLine();

                while (newName.isBlank()) {
                    System.out.println("Name cannot be empty.");
                    System.out.print("Enter new name: ");
                    newName = sc.nextLine();
                }

                System.out.print("Enter new age: ");
                int newAge = sc.nextInt();

                while (newAge <= 0) {
                    System.out.println("Age must be positive.");
                    System.out.print("Enter new age: ");
                    newAge = sc.nextInt();
                }

                s.setName(newName);
                s.setAge(newAge);

                System.out.println("Student details updated succesfully");

                found = true;
                break;

            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }
}
