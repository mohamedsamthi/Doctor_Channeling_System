package datastructures;

import model.Doctor;

public class DoctorStack {

    private Node top;

    private class Node {
        Doctor data;
        Node next;

        Node(Doctor data) {
            this.data = data;
            this.next = null;
        }
    }

    // Push (Add Doctor)
    public void push(Doctor doctor) {
        Node node = new Node(doctor);
        node.next = top;
        top = node;
    }

    // Display All Doctors
    public void display() {
        if (top == null) {
            System.out.println("No doctors available.");
            return;
        }

        Node temp = top;
        while (temp != null) {
            temp.data.display();
            temp = temp.next;
        }
    }

    // Search Doctor by Name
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
            System.out.println("Doctor not found.");
        }
    }
}
