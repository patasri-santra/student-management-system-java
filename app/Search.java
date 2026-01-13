package app;

import java.util.ArrayList;
import java.util.Scanner;

public class Search {
    public static void searchbyId(Scanner sc, ArrayList<Student> allStud){
         if (allStud.isEmpty()) {
            System.out.println("There is no student to serch.");
        }

        int id = sc.nextInt();
        boolean found = false;

        for(Student s:allStud){
            if(s.getId() == id){
                System.out.println("Found student details");
                System.out.println("---- student Details----");
                System.out.println("Name:" + s.getName());
                System.out.println("Age:" + s.getAge());
                System.out.println("Id:" + s.getId());
                found = true;
                break;
            }
        }

        if(found == false){
            System.out.println("Student not found");
        }
    }
}
