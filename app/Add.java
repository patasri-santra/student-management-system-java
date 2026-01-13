package app;
import java.util.Scanner;
import java.util.ArrayList;

public class Add {

    private static int nextId;

    public static void addUser(Scanner sc, ArrayList<Student> allStud) {
        
        sc.nextLine();
        
        System.out.print("What is the name: ");
        String name = sc.nextLine();

        while(name.isBlank()){
            System.out.println("name cannot be blank");
             System.out.print("What is the name: ");
             name = sc.nextLine();;
        }

        System.out.print("What is the age: ");
        int age = sc.nextInt();

        while(age<0){
            System.out.println("age cannot be negative");
            System.out.print("What is the age: ");
            age = sc.nextInt();
        }

        int id = nextId++;

        Student student = new Student(name, age, id);
        allStud.add(student);

        System.out.println("Student added successfully.");
    }
}
