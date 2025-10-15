package controller;

import java.util.Scanner;

public class HospitalMain {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		AdminController adminController = new AdminController();
        DoctorController doctorController = new DoctorController();
        PatientController patientController = new PatientController();
        AppointmentController appointmentController = new AppointmentController();
		
		while(true) {
			System.out.println("         HOSPITAL MANAGEMENT SYSTEM          ");
			System.out.println("===========================================");
			System.out.println("1.  Admin Module");
			System.out.println("2. Doctor Module");
			System.out.println("3. Patient Module");
            System.out.println("4. Appointment Module");
            System.out.println("5. Billing Module");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            
            
            switch (choice) {
            case 1:
                AdminController.adminMenu();
                break;
            case 2:
                DoctorController.doctorMenu();
                break;
            case 3:
                PatientController.patientMenu();
                break;
            case 4:
                AppointmentController.appointmentMenu();
                break;
            case 5:
            	BillingController.billingMenu();
            	break;
            case 6:
                System.out.println("Thank you for using Hospital Management System ");
                sc.close();
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice! Please try again.");
        }
		}
	
		
	}
}


