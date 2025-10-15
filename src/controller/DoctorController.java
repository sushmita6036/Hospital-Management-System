package controller;

import Model.Doctor;
import Service.DoctorServiceImpl;
import java.util.List;
import java.util.Scanner;

public class DoctorController {

    public static void doctorMenu() {
        DoctorServiceImpl service = new DoctorServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== 👨‍⚕️ DOCTOR MENU =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Update Doctor");
            System.out.println("4. Delete Doctor");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Specialization: ");
                    String specialization = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    Doctor doctor = new Doctor(0, name, specialization, phone, email);
                    if (service.addDoctor(doctor))
                        System.out.println("✅ Doctor added successfully!");
                    else
                        System.out.println("❌ Failed to add doctor.");
                    break;

                case 2:
                    List<Doctor> doctors = service.getAllDoctors();
                    System.out.println("\n--- Doctor List ---");
                    for (Doctor d : doctors)
                        System.out.println(d);
                    break;

                case 3:
                    System.out.print("Enter Doctor ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Specialization: ");
                    String newSpec = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();
                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    Doctor update = new Doctor(id, newName, newSpec, newPhone, newEmail);
                    if (service.updateDoctor(update))
                        System.out.println("✅ Doctor updated successfully!");
                    else
                        System.out.println("❌ Failed to update doctor.");
                    break;

                case 4:
                    System.out.print("Enter Doctor ID to delete: ");
                    int deleteId = sc.nextInt();
                    if (service.deleteDoctor(deleteId))
                        System.out.println("✅ Doctor deleted successfully!");
                    else
                        System.out.println("❌ Failed to delete doctor.");
                    break;

                case 5:
                    System.out.println("🔙 Returning to Main Menu...");
                    break;

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}
