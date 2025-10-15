package controller;

import Model.Patient;
import Service.PatientServiceImpl;
import java.util.List;
import java.util.Scanner;

public class PatientController {

    public static void patientMenu() {
        PatientServiceImpl service = new PatientServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== 🧍‍♂️ PATIENT MENU =====");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Enter Address: ");
                    String address = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();

                    Patient patient = new Patient(0, name, age, gender, address, phone, disease);
                    if (service.addPatient(patient))
                        System.out.println("✅ Patient added successfully!");
                    else
                        System.out.println("❌ Failed to add patient.");
                    break;

                case 2:
                    List<Patient> patients = service.getAllPatients();
                    System.out.println("\n--- Patient List ---");
                    for (Patient p : patients)
                        System.out.println(p);
                    break;

                case 3:
                    System.out.print("Enter Patient ID to update: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Gender: ");
                    String newGender = sc.nextLine();
                    System.out.print("Enter New Address: ");
                    String newAddress = sc.nextLine();
                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();
                    System.out.print("Enter New Disease: ");
                    String newDisease = sc.nextLine();

                    Patient updated = new Patient(id, newName, newAge, newGender, newAddress, newPhone, newDisease);
                    if (service.updatePatient(updated))
                        System.out.println("✅ Patient updated successfully!");
                    else
                        System.out.println("❌ Failed to update patient.");
                    break;

                case 4:
                    System.out.print("Enter Patient ID to delete: ");
                    int deleteId = sc.nextInt();
                    if (service.deletePatient(deleteId))
                        System.out.println("✅ Patient deleted successfully!");
                    else
                        System.out.println("❌ Failed to delete patient.");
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
