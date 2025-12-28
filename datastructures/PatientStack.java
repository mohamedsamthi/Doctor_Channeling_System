package datastructures;

import model.Patient;

public class PatientStack {

    private Node top;

    private class Node {
        Patient data;
        Node next;

        Node(Patient data) {
            this.data = data;
            this.next = null;
        }
    }

    // Push patient (Register)
    public void push(Patient patient) {
        Node node = new Node(patient);
        node.next = top;
        top = node;
        System.out.println("Patient registered successfully.");
    }

    // Display all patients
    public void display() {
        if (top == null) {
            System.out.println("No patients available.");
            return;
        }

        Node temp = top;
        while (temp != null) {
            temp.data.display();
            temp = temp.next;
        }
    }

    // Search patient
    public void searchByName(String name) {
        Node temp = top;
        boolean found = false;

        while (temp != null) {
            if (temp.data.getName().equalsIgnoreCase(name)) {
                temp.data.display();
                found = true;
                break;
            }
            temp = temp.next;
        }

        if (!found) {
            System.out.println("Patient not found.");
        }
    }

    // Medical history
    public void viewMedicalHistory(String name) {
        Node temp = top;
        while (temp != null) {
            if (temp.data.getName().equalsIgnoreCase(name)) {
                System.out.println("Medical History: " + temp.data.getMedicalHistory());
                return;
            }
            temp = temp.next;
        }
        System.out.println("Patient not found.");
    }

    // ---------------- SORTING SECTION ----------------

    // Bubble Sort by Age
    public void bubbleSortByAge() {
        if (top == null) return;

        boolean swapped;
        do {
            swapped = false;
            Node temp = top;

            while (temp.next != null) {
                if (temp.data.getAge() > temp.next.data.getAge()) {
                    Patient p = temp.data;
                    temp.data = temp.next.data;
                    temp.next.data = p;
                    swapped = true;
                }
                temp = temp.next;
            }
        } while (swapped);

        System.out.println("Patients sorted by age using Bubble Sort.");
    }

    // Selection Sort by Age
    public void selectionSortByAge() {
        for (Node i = top; i != null; i = i.next) {
            Node min = i;
            for (Node j = i.next; j != null; j = j.next) {
                if (j.data.getAge() < min.data.getAge()) {
                    min = j;
                }
            }
            Patient temp = i.data;
            i.data = min.data;
            min.data = temp;
        }
        System.out.println("Patients sorted by age using Selection Sort.");
    }
}
