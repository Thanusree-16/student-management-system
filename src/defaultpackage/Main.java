import java.util.Scanner;

import service.StudentService;
import users.Admin;
import users.NormalUser;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        int choice;

        do {
            System.out.println("\n===== LOGIN MENU =====");
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                Admin admin = new Admin("Gorya");
                admin.role();

                int adminChoice;

                do {
                    System.out.println("\n----- ADMIN MENU -----");
                    System.out.println("1. Add Student");
                    System.out.println("2. View Students");
                    System.out.println("3. Update Student");
                    System.out.println("4. Delete Student");
                    System.out.println("5. Admin Logout");
                    System.out.print("Enter choice: ");

                    adminChoice = sc.nextInt();

                    switch (adminChoice) {

                    case 1:
                        service.addStudent();
                        break;

                    case 2:
                        service.ViewStudent();
                        break;

                    case 3:
                        service.updateStudent();
                        break;

                    case 4:
                        service.deleteStudent();
                        break;

                    case 5:
                        System.out.println("Admin Logout Successful");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                } while (adminChoice != 5);

                break;

            case 2:

                NormalUser user = new NormalUser("Guest");
                user.role();

                int userChoice;

                do {
                    System.out.println("\n===== USER MENU =====");
                    System.out.println("1. View Students");
                    System.out.println("2. Logout");
                    System.out.print("Enter choice: ");

                    userChoice = sc.nextInt();

                    switch (userChoice) {

                    case 1:
                        service.ViewStudent();
                        break;

                    case 2:
                        System.out.println("User Logout Successful");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                    }

                } while (userChoice != 2);

                break;

            case 3:
                System.out.println("Exiting Program...");
                break;

            default:
                System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        sc.close();
    }
}