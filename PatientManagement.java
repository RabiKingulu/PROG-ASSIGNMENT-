import java.util.ArrayList;
import java.util.List;

// Manages patient operations including registration, search, update, delete, display, and sorting
public class PatientManagement {

    // List to store all registered patients in memory
    private List<Patient> patientList = new ArrayList<>();

    // Registers a new patient after checking for duplicate IDs
    public boolean registerPatient(Patient patient) {
        if (searchPatient(patient.getPatientId()) != null) {
            System.out.println("Error: Patient ID already exists.");
            return false;
        }
        patientList.add(patient);
        System.out.println("Patient registered successfully.");
        return true;
    }

    // Searches for a patient using their unique Patient ID
    public Patient searchPatient(String patientId) {
        for (Patient p : patientList) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                return p;
            }
        }
        return null;
    }

    // Updates the medical condition and age of an existing patient
    public boolean updatePatient(String patientId, String newCondition, int newAge) {
        Patient p = searchPatient(patientId);
        if (p != null) {
            p.setMedicalCondition(newCondition);
            p.setAge(newAge);
            System.out.println("Patient details updated successfully.");
            return true;
        }
        System.out.println("Error: Patient not found.");
        return false;
    }

    // Deletes a patient record from the list using their Patient ID
    public boolean deletePatient(String patientId) {
        Patient p = searchPatient(patientId);
        if (p != null) {
            patientList.remove(p);
            System.out.println("Patient deleted successfully.");
            return true;
        }
        System.out.println("Error: Patient not found.");
        return false;
    }

    // Displays details for all registered patients
    public void displayAllPatients() {
        if (patientList.isEmpty()) {
            System.out.println("No registered patients found.");
            return;
        }
        System.out.println("\n--- Registered Patients ---");
        for (Patient p : patientList) {
            p.displayDetails();
        }
    }

    // Sorts patients alphabetically by last name using bubble sort
    public void sortByLastName() {
        for (int i = 0; i < patientList.size() - 1; i++) {
            for (int j = 0; j < patientList.size() - i - 1; j++) {
                if (patientList.get(j).getLastName().compareToIgnoreCase(patientList.get(j + 1).getLastName()) > 0) {
                    Patient temp = patientList.get(j);
                    patientList.set(j, patientList.get(j + 1));
                    patientList.set(j + 1, temp);
                }
            }
        }
    }

    // Sorts patients by Patient ID using bubble sort
    public void sortByPatientId() {
        for (int i = 0; i < patientList.size() - 1; i++) {
            for (int j = 0; j < patientList.size() - i - 1; j++) {
                if (patientList.get(j).getPatientId().compareToIgnoreCase(patientList.get(j + 1).getPatientId()) > 0) {
                    Patient temp = patientList.get(j);
                    patientList.set(j, patientList.get(j + 1));
                    patientList.set(j + 1, temp);
                }
            }
        }
    }

    // Returns the entire patient list
    public List<Patient> getPatientList() {
        return patientList;
    }
                 }
