package datastructures;

import java.util.LinkedList;
import java.util.Queue;
import model.Appointment;

public class AppointmentQueue {

    private Queue<Appointment> queue;

    public AppointmentQueue() {
        queue = new LinkedList<>();
    }

    // ---------------- BOOK APPOINTMENT ----------------
    public void enqueue(Appointment a) {
        queue.add(a);
        System.out.println("Appointment booked successfully for patient: " + a.patientName);
    }

    // ---------------- VIEW ALL APPOINTMENTS ----------------
    public void display() {
        if (queue.isEmpty()) {
            System.out.println("No appointments available.");
            return;
        }

        System.out.println("--- Appointment List ---");
        for (Appointment a : queue) {
            System.out.println("Patient: " + a.patientName + " | Doctor: " + a.doctorName);
        }
    }

    // ---------------- CANCEL BY PATIENT ----------------
    public void cancelByPatient(String patientName) {
        if (queue.isEmpty()) {
            System.out.println("No appointments to cancel.");
            return;
        }

        boolean found = false;
        Queue<Appointment> tempQueue = new LinkedList<>();

        for (Appointment a : queue) {
            if (!found && a.patientName.equalsIgnoreCase(patientName)) {
                found = true; // skip this appointment (cancel)
                continue;
            }
            tempQueue.add(a);
        }

        queue = tempQueue;

        if (found) {
            System.out.println("Appointment cancelled for patient: " + patientName);
        } else {
            System.out.println("Appointment not found for patient: " + patientName);
        }
    }

    // ---------------- REMOVE FIRST APPOINTMENT ----------------
    public void dequeue() {
        if (queue.isEmpty()) {
            System.out.println("No appointments to remove.");
        } else {
            Appointment removed = queue.poll();
            System.out.println("Removed appointment for patient: " + removed.patientName);
        }
    }

    // ---------------- VIEW BY PATIENT ----------------
    public void viewByPatient(String patientName) {
        boolean found = false;
        for (Appointment a : queue) {
            if (a.patientName.equalsIgnoreCase(patientName)) {
                System.out.println("Patient: " + a.patientName + " | Doctor: " + a.doctorName);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointments found for patient: " + patientName);
        }
    }

    // ---------------- APPOINTMENT HISTORY ----------------
    public void appointmentHistory(String patientName) {
        boolean found = false;
        System.out.println("--- Appointment History for " + patientName + " ---");
        for (Appointment a : queue) {
            if (a.patientName.equalsIgnoreCase(patientName)) {
                System.out.println("Doctor: " + a.doctorName);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No appointment history found for " + patientName);
        }
    }
}
