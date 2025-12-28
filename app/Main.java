package app;

import java.util.Scanner;

import datastructures.*;
import model.*;
import service.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ================= DATA STRUCTURES =================
        PatientStack patientStack = new PatientStack();
        DoctorStack doctorStack = new DoctorStack();
        AppointmentQueue appointmentQueue = new AppointmentQueue();
        WaitingListQueue waitingListQueue = new WaitingListQueue();

        // ================= SERVICES =================
        AuthService authService = new AuthService();
        ReceptionService receptionService =
                new ReceptionService(patientStack, doctorStack, appointmentQueue, waitingListQueue);
        PatientService patientService =
                new PatientService(appointmentQueue, waitingListQueue);

        boolean systemRunning = true;

        while (systemRunning) {

            System.out.println("\n========= LOGIN MENU =========");
            System.out.println("1. Receptionist Login");
            System.out.println("2. Patient");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                // ================= RECEPTIONIST LOGIN =================
                if (choice == 1) {

                    System.out.print("Username: ");
                    String user = sc.nextLine();
                    System.out.print("Password: ");
                    String pass = sc.nextLine();

                    if (!authService.receptionistLogin(user, pass)) {
                        throw new Exception("Invalid Receptionist Login");
                    }

                    System.out.println("Receptionist login successful.");

                    boolean receptionistMenu = true;
                    while (receptionistMenu) {

                        System.out.println("\n=== RECEPTIONIST MENU ===");
                        System.out.println("1. Register New Patient");
                        System.out.println("2. Add Doctor");
                        System.out.println("3. Search Patient");
                        System.out.println("4. Search Doctor");
                        System.out.println("5. View All Doctors");
                        System.out.println("6. Book Appointment");
                        System.out.println("7. View All Appointments");
                        System.out.println("8. Cancel Appointment");
                        System.out.println("9. View Waiting List");
                        System.out.println("10. View Patient Medical History");
                        System.out.println("11. Reschedule Appointment");
                        System.out.println("12. Sort Patients by Age");
                        System.out.println("13. Back to Login");
                        System.out.print("Enter choice: ");

                        int r = sc.nextInt();
                        sc.nextLine();

                        switch (r) {

                            case 1:
                                System.out.print("Patient Name: ");
                                String pn = sc.nextLine();
                                System.out.print("Phone: ");
                                String ph = sc.nextLine();
                                System.out.print("Email: ");
                                String em = sc.nextLine();
                                System.out.print("City: ");
                                String ct = sc.nextLine();
                                System.out.print("Age: ");
                                int ag = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Medical History: ");
                                String mh = sc.nextLine();

                                receptionService.registerPatient(
                                        new Patient(pn, ph, em, ct, ag, mh));
                                break;

                            case 2:
                                System.out.print("Doctor ID: ");
                                int id = sc.nextInt();
                                sc.nextLine();
                                System.out.print("Doctor Name: ");
                                String dn = sc.nextLine();
                                System.out.print("Specialization: ");
                                String sp = sc.nextLine();
                                System.out.print("Available Time Slot: ");
                                String ts = sc.nextLine();
                                System.out.print("Consultation Fee: ");
                                double fee = sc.nextDouble();

                                receptionService.addDoctor(
                                        new Doctor(id, dn, sp, ts, fee));
                                break;

                            case 3:
                                System.out.print("Enter Patient Name: ");
                                patientStack.searchByName(sc.nextLine());
                                break;

                            case 4:
                                System.out.print("Enter Doctor Name: ");
                                doctorStack.searchByName(sc.nextLine());
                                break;

                            case 5:
                                doctorStack.display();
                                break;

                            case 6:
                                System.out.print("Patient Name: ");
                                String ap = sc.nextLine();
                                System.out.print("Doctor Name: ");
                                String ad = sc.nextLine();
                                receptionService.bookAppointment(ap, ad);
                                break;

                            case 7:
                                receptionService.viewAppointments();
                                break;

                            // ========== CANCEL APPOINTMENT BY PATIENT ==========
                            case 8:
                                System.out.println("\nCurrent Appointments:");
                                appointmentQueue.display();

                                System.out.print("\nEnter Patient Name to Cancel Appointment: ");
                                String cancelName = sc.nextLine();

                                appointmentQueue.cancelByPatient(cancelName);
                                waitingListQueue.process();
                                break;

                            case 9:
                                waitingListQueue.process();
                                break;

                            case 10:
                                System.out.print("Patient Name: ");
                                patientStack.viewMedicalHistory(sc.nextLine());
                                break;

                            case 11:
                                System.out.print("Enter Patient Name to Reschedule: ");
                                String rsName = sc.nextLine();
                                waitingListQueue.add(rsName);
                                System.out.println(
                                        "Appointment rescheduled. Patient added to waiting list."
                                );
                                break;

                            // ========== SORT PATIENTS BY AGE ==========
                            case 12:
                                System.out.println("\n--- Before Sorting ---");
                                patientStack.display();

                                System.out.println("\nChoose Sorting Method:");
                                System.out.println("1. Bubble Sort");
                                System.out.println("2. Selection Sort");
                                System.out.print("Enter choice: ");

                                int s = sc.nextInt();
                                sc.nextLine();

                                if (s == 1) {
                                    patientStack.bubbleSortByAge();
                                } else if (s == 2) {
                                    patientStack.selectionSortByAge();
                                } else {
                                    System.out.println("Invalid sorting option.");
                                }

                                System.out.println("\n--- After Sorting ---");
                                patientStack.display();
                                break;

                            case 13:
                                receptionistMenu = false;
                                break;

                            default:
                                System.out.println("Invalid option.");
                        }
                    }
                }

                // ================= PATIENT LOGIN =================
                else if (choice == 2) {

                    System.out.println("\n--- PATIENT ACCESS ---");
                    System.out.println("1. Register Patient");
                    System.out.println("2. Login Patient");
                    System.out.print("Enter choice: ");

                    int pc = sc.nextInt();
                    sc.nextLine();

                    if (pc == 1) {

                        System.out.print("Create Username: ");
                        String u = sc.nextLine();
                        System.out.print("Create Password: ");
                        String p = sc.nextLine();

                        if (authService.registerPatient(u, p)) {
                            System.out.println("Patient registered successfully. Please login.");
                        } else {
                            System.out.println("Username already exists.");
                        }
                    }

                    else if (pc == 2) {

                        System.out.print("Username: ");
                        String u = sc.nextLine();
                        System.out.print("Password: ");
                        String p = sc.nextLine();

                        if (!authService.patientLogin(u, p)) {
                            throw new Exception("Invalid Patient Login");
                        }

                        System.out.println("Patient login successful.");

                        boolean patientMenu = true;
                        while (patientMenu) {

                            System.out.println("\n=== PATIENT MENU ===");
                            System.out.println("1. Search Doctors");
                            System.out.println("2. Book Appointment");
                            System.out.println("3. View My Appointments");
                            System.out.println("4. Cancel Appointment");
                            System.out.println("5. Reschedule Appointment");
                            System.out.println("6. Medical History");
                            System.out.println("7. Appointment History");
                            System.out.println("8. Back");
                            System.out.print("Enter choice: ");

                            int pch = sc.nextInt();
                            sc.nextLine();

                            switch (pch) {

                                case 1:
                                    patientService.searchDoctors(doctorStack);
                                    break;

                                case 2:
                                    System.out.print("Your Name: ");
                                    String pn2 = sc.nextLine();
                                    System.out.print("Doctor Name: ");
                                    String dn2 = sc.nextLine();
                                    patientService.bookAppointment(pn2, dn2);
                                    break;

                                case 3:
                                    System.out.print("Your Name: ");
                                    patientService.viewMyAppointments(sc.nextLine());
                                    break;

                                case 4:
                                    patientService.cancelAppointment();
                                    break;

                                case 5:
                                    System.out.print("Your Name: ");
                                    patientService.rescheduleAppointment(sc.nextLine());
                                    break;

                                case 6:
                                    System.out.print("Your Name: ");
                                    patientService.viewMedicalHistory(
                                            patientStack, sc.nextLine());
                                    break;

                                case 7:
                                    System.out.print("Your Name: ");
                                    patientService.appointmentHistory(sc.nextLine());
                                    break;

                                case 8:
                                    patientMenu = false;
                                    break;

                                default:
                                    System.out.println("Invalid option.");
                            }
                        }
                    }
                }

                else {
                    systemRunning = false;
                    System.out.println("System exited successfully.");
                }

            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }

        sc.close();
    }
}
