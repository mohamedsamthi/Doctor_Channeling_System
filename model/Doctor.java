package model;

public class Doctor {

    // Private fields (Encapsulation)
    private int id;
    private String name;
    private String specialization;
    private String availableTimeSlot;
    private double fee;

    // Constructor
    public Doctor(int id, String name, String specialization, String availableTimeSlot, double fee) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.availableTimeSlot = availableTimeSlot;
        this.fee = fee;
    }

    // Getter methods (field usage)
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public String getAvailableTimeSlot() {
        return availableTimeSlot;
    }

    public double getFee() {
        return fee;
    }

    // Display method (uses all fields)
    public void display() {
        System.out.println(
            "Doctor ID: " + id +
            " | Name: " + name +
            " | Specialization: " + specialization +
            " | Time Slot: " + availableTimeSlot +
            " | Fee: Rs." + fee
        );
    }
}
