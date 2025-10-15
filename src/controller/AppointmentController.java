package controller;

import Model.Appointment;
import Service.AppointmentServiceImpl;
import java.util.List;
import java.util.Scanner;

public class AppointmentController {

    public static void appointmentMenu() {
        AppointmentServiceImpl service = new AppointmentServiceImpl();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== 📅 APPOINTMENT MENU =====");
            System.out.println("1. Add Appointment");
            System.out.println("2. View All Appointments");
            System.out.println("3. Update Appointment");
            System.out.println("4. Delete Appointment");
            System.out.println("5. Back to Main Menu");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    int patientId = sc.nextInt();
                    System.out.print("Enter Doctor ID: ");
                    int doctorId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();
                    System.out.print("Enter Time (HH:MM): ");
                    String time = sc.nextLine();

                    Appointment appointment = new Appointment(0, patientId, doctorId, date, time);
                    	
                    
                    if (service.bookAppointment(appointment))
                        System.out.println("✅ Appointment added successfully!");
                    else
                        System.out.println("❌ Failed to add appointment.");
                    break;
                    

                case 2:
                    List<Appointment> appointments = service.getAllAppointments();
                    System.out.println("\n--- Appointment List ---");
                    for (Appointment a : appointments)
                        System.out.println(a);
                    break;

                case 3:
                    System.out.print("Enter Appointment ID to update: ");
                    int id = sc.nextInt();
                    System.out.print("Enter New Patient ID: ");
                    int newPatientId = sc.nextInt();
                    System.out.print("Enter New Doctor ID: ");
                    int newDoctorId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Date (YYYY-MM-DD): ");
                    String newDate = sc.nextLine();
                    System.out.print("Enter New Time (HH:MM): ");
                    String newTime = sc.nextLine();

                    Appointment updated = new Appointment(id, newPatientId, newDoctorId, newDate, newTime);
                    if (service.updateAppointment(updated))
                        System.out.println("✅ Appointment updated successfully!");
                    else
                        System.out.println("❌ Failed to update appointment.");
                    break;

                case 4:
                    System.out.print("Enter Appointment ID to cancel: ");
                    int cancelId = sc.nextInt();
                    if (service.cancelAppointment(cancelId))
                        System.out.println("✅ Appointment deleted successfully!");
                    else
                        System.out.println("❌ Failed to delete appointment.");
                    break;

                case 5:
                    System.out.println(" Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }
}
