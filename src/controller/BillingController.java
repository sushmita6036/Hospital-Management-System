package controller;

import Model.Billing;
import Service.BillingServiceImpl;
import java.util.List;
import java.util.Scanner;

public class BillingController {

    public static void billingMenu() {
        BillingServiceImpl service = new BillingServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== 💰 BILLING MENU =====");
            System.out.println("1. Generate Bill");
            System.out.println("2. View All Bills");
            System.out.println("3. Delete Bill");
            System.out.println("4. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int patientId = sc.nextInt();
                    System.out.print("Enter App ID: ");
                    int appId = sc.nextInt();
                    System.out.print("Enter Total Amount: ");
                    double amount = sc.nextDouble();

                    Billing bill = new Billing(0, patientId, appId, amount, null);
                    if (service.generateBill(bill))
                        System.out.println("✅ Bill generated successfully!");
                    else
                        System.out.println("❌ Failed to generate bill.");
                    break;

                case 2:
                    List<Billing> bills = service.getAllBills();
                    System.out.println("\n--- Billing List ---");
                    for (Billing b : bills)
                        System.out.println(b);
                    break;

                case 3:
                    System.out.print("Enter Bill ID to delete: ");
                    int id = sc.nextInt();
                    if (service.deleteBill(id))
                        System.out.println("✅ Bill deleted successfully!");
                    else
                        System.out.println("❌ Failed to delete bill.");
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
