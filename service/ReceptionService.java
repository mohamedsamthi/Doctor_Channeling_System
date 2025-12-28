package service;

import datastructures.*;
import model.*;

public class ReceptionService {

    private PatientStack patientStack;
    private DoctorStack doctorStack;
    private AppointmentQueue appointmentQueue;
    private WaitingListQueue waitingListQueue;

    public ReceptionService(
            PatientStack patientStack,
            DoctorStack doctorStack,
            AppointmentQueue appointmentQueue,
            WaitingListQueue waitingListQueue) {

        this.patientStack = patientStack;
        this.doctorStack = doctorStack;
        this.appointmentQueue = appointmentQueue;
        this.waitingListQueue = waitingListQueue;
    }

    // Register Patient
    public void registerPatient(Patient patient) {
        patientStack.push(patient);
        System.out.println("Patient registered successfully.");
    }

    // Add Doctor
    public void addDoctor(Doctor doctor) {
        doctorStack.push(doctor);
        System.out.println("Doctor added successfully.");
    }

    // View Doctors
    public void viewDoctors() {
        doctorStack.display();
    }

    // Book Appointment
    public void bookAppointment(String patientName, String doctorName) {
        appointmentQueue.enqueue(new Appointment(patientName, doctorName));
    }

    // View Appointments
    public void viewAppointments() {
        appointmentQueue.display();
    }

    // Cancel Appointment
    public void cancelAppointment() {
        appointmentQueue.dequeue();
        waitingListQueue.process();
    }

    // View Waiting List
    public void viewWaitingList() {
        waitingListQueue.process();
    }
}
