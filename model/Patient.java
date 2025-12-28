package model;

public class Patient {

    // Private fields (Encapsulation)
    private String name;
    private String phone;
    private String email;
    private String city;
    private int age;
    private String medicalHistory;

    // Constructor
    public Patient(String name, String phone, String email, String city, int age, String medicalHistory) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.city = city;
        this.age = age;
        this.medicalHistory = medicalHistory;
    }

    // Getter methods (field usage)
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public String getCity() {
        return city;
    }

    public int getAge() {
        return age;
    }

    public String getMedicalHistory() {
        return medicalHistory;
    }

    // Display method (uses all fields)
    public void display() {
        System.out.println(
            "Name: " + name +
            " | Phone: " + phone +
            " | Email: " + email +
            " | City: " + city +
            " | Age: " + age +
            " | Medical History: " + medicalHistory
        );
    }
}
