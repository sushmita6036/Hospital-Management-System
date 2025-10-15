package controller;

import Model.Admin;
import Service.AdminServiceImpl;
import java.util.List;
import java.util.Scanner;

public class AdminController {

    public static void adminMenu() {
        AdminServiceImpl service = new AdminServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== 🧑‍💼 ADMIN MENU =====");
            System.out.println("1. Add Admin");
            System.out.println("2. View All Admins");
            System.out.println("3. Delete Admin");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Username: ");
                    String username = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String password = sc.nextLine();

                    Admin admin = new Admin(0, name, username, password);
                    if (service.addAdmin(admin))
                        System.out.println("✅ Admin added successfully!");
                    else
                        System.out.println("❌ Failed to add admin.");
                    break;

                case 2:
                    List<Admin> admins = service.getAllAdmins();
                    System.out.println("\n--- Admin List ---");
                    for (Admin a : admins)
                        System.out.println(a);
                    break;

                case 3:
                    System.out.print("Enter Admin ID to delete: ");
                    int id = sc.nextInt();
                    if (service.deleteAdmin(id))
                        System.out.println("✅ Admin deleted successfully!");
                    else
                        System.out.println("❌ Failed to delete admin.");
                    break;

                case 4:
                    System.out.println("🔙 Returning to Main Menu...");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 4);
    }
}
