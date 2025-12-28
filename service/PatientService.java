package service;

import datastructures.*;
import model.Appointment;

public class PatientService {

    private AppointmentQueue appointmentQueue;
    private WaitingListQueue waitingListQueue;

    public PatientService(AppointmentQueue appointmentQueue,
                          WaitingListQueue waitingListQueue) {
        this.appointmentQueue = appointmentQueue;
        this.waitingListQueue = waitingListQueue;
    }

    // 1. Search Doctors
    public void searchDoctors(DoctorStack doctorStack) {
        doctorStack.display();
    }

    // 2. Book Appointment
    public void bookAppointment(String patientName, String doctorName) {
        appointmentQueue.enqueue(new Appointment(patientName, doctorName));
    }

    // 3. View My Appointments
    public void viewMyAppointments(String patientName) {
        appointmentQueue.viewByPatient(patientName);
    }

    // 4. Cancel Appointment
    public void cancelAppointment() {
        appointmentQueue.dequeue();
    }

    // 5. Reschedule Appointment (adds to waiting list with automatic message)
    public void rescheduleAppointment(String patientName) {
        waitingListQueue.add(patientName);
        System.out.println(
            "You have been added to the waiting list. " +
            "We will notify you when a slot becomes available."
        );
    }

    // 6. View Medical History
    public void viewMedicalHistory(PatientStack patientStack, String patientName) {
        patientStack.viewMedicalHistory(patientName);
    }

    // 7. Appointment History
    public void appointmentHistory(String patientName) {
        appointmentQueue.appointmentHistory(patientName);
    }
}
