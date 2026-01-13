package app;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Delete {
    public static void deletebyId(Scanner sc, ArrayList<Student> allStud){
         if (allStud.isEmpty()) {
            System.out.println("There is no student to delete.");
        }

        int id = sc.nextInt();
        boolean found = false;

        Iterator<Student> iterator = allStud.iterator();

        while (iterator.hasNext()) {
            Student s = iterator.next();
            if(s.getId() == id){
                iterator.remove();
                found = true;
                System.out.println("Student details of id:" + id + "is succesfully deleted");
                break;
            }
            
        }

        if(found == false){
            System.out.println("Student not found with id:" + id);
        }

    }
}
