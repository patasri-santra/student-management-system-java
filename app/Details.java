package app;

import java.util.ArrayList;

public class Details {
    public static void showDetails(ArrayList<Student> allStud) {

        if (allStud.isEmpty()) {
            System.out.println("There is no student to show.");
        }

        System.out.println("\n--- Student Details ---");

        for (Student s : allStud) {
            System.out.println("Name: " + s.getName());
            System.out.println("Age: " + s.getAge());
            System.out.println("Id: " + s.getId());
        }

        System.out.println("------------");

    }
}
