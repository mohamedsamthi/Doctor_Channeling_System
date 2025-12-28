package service;

import java.util.HashMap;

public class AuthService {

    // Receptionist fixed credentials
    private final String RECEPTION_USER = "reception";
    private final String RECEPTION_PASS = "1234";

    // Store registered patients (username, password)
    private HashMap<String, String> patientAccounts;

    public AuthService() {
        patientAccounts = new HashMap<>();
    }

    // Receptionist Login
    public boolean receptionistLogin(String username, String password) {
        return username.equals(RECEPTION_USER) && password.equals(RECEPTION_PASS);
    }

    // Patient Registration
    public boolean registerPatient(String username, String password) {
        if (patientAccounts.containsKey(username)) {
            return false; // already registered
        }
        patientAccounts.put(username, password);
        return true;
    }

    // Patient Login
    public boolean patientLogin(String username, String password) {
        if (!patientAccounts.containsKey(username)) {
            return false;
        }
        return patientAccounts.get(username).equals(password);
    }
}
