package app;

import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int count = 0;

        ArrayList<Student> allStud = FileUtil.loadFromFile();

        while (count != 7) {

            Show.showDetails();

            if (sc.hasNextInt()) {
                count = sc.nextInt();

                if (count == 1) {

                    Add.addUser(sc, allStud);

                } else if (count == 2) {
                    Details.showDetails(allStud);

                } else if (count == 3) {
                    Delete.deletebyId(sc, allStud);

                } else if (count == 4) {
                    Search.searchbyId(sc, allStud);

                } else if (count == 5) {
                    Update.updatestudentbyId(sc, allStud);

                } else if (count == 6) {
                    FileUtil.saveToFile(allStud);
                

                } else if (count == 7) {
                    System.out.println("You have exited the system. Goodbye!");
                } else {
                    System.out.println("Invalid choice");
                }

            } else {
                System.out.println("Please enter a valid number.");
                sc.next();
            }
        }

        sc.close();
    }
}
