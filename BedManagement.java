import java.util.List;

// Handles 20 ward beds in a 4x5 layout, bed allocations, releases, and layout views
public class BedManagement {

    // 4x5 2D array matrix representing 20 beds
    private String[][] bedLayout;
    
    // Total capacity fixed at 20 beds
    private final int totalBeds = 20;

    // Constructor initializes the 4x5 grid with bed IDs (B01 to B20)
    public BedManagement() {
        bedLayout = new String[4][5];
        initializeBeds();
    }

    // Fills the 2D array with formatted bed codes B01 through B20
    private void initializeBeds() {
        int bedCounter = 1;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                bedLayout[row][col] = String.format("B%02d", bedCounter++);
            }
        }
    }

    // Displays the complete 4x5 ward matrix layout in console
    public void displayWardLayout() {
        System.out.println("\n--- Current Ward Layout (4x5) ---");
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                System.out.print(bedLayout[row][col] + "\t");
            }
            System.out.println();
        }
    }

    // Displays all unallocated/available beds
    public void displayAvailableBeds(List<Patient> patientList) {
        System.out.println("\n--- Available Beds ---");
        boolean found = false;
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                String bedId = bedLayout[row][col];
                if (!isBedOccupied(bedId, patientList)) {
                    System.out.print(bedId + " ");
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.print("No beds available.");
        }
        System.out.println();
    }

    // Displays all currently occupied beds along with patient IDs
    public void displayOccupiedBeds(List<Patient> patientList) {
        System.out.println("\n--- Occupied Beds ---");
        boolean found = false;
        for (Patient p : patientList) {
            if (p instanceof Inpatient) {
                Inpatient inp = (Inpatient) p;
                if (inp.getBedNumber() != null && !inp.getBedNumber().isEmpty()) {
                    System.out.println("Bed: " + inp.getBedNumber() + " -> Assigned to Patient ID: " + inp.getPatientId());
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No beds are currently occupied.");
        }
    }

    // Allocates an available bed specifically to an Inpatient
    public boolean allocateBed(String patientId, String bedId, PatientManagement pm) {
        Patient p = pm.searchPatient(patientId);

        // Validation check for patient existence
        if (p == null) {
            System.out.println("Error: Patient ID not found.");
            return false;
        }

        // Rule: Only Inpatients can get a bed allocation
        if (!(p instanceof Inpatient)) {
            System.out.println("Error: Only Inpatients can be assigned a hospital bed.");
            return false;
        }

        Inpatient inpatient = (Inpatient) p;

        // Check if patient already has a bed assigned
        if (inpatient.getBedNumber() != null && !inpatient.getBedNumber().isEmpty()) {
            System.out.println("Error: Patient already has Bed " + inpatient.getBedNumber() + " assigned.");
            return false;
        }

        // Check if ward is fully booked (20/20 beds occupied)
        if (getOccupiedBedCount(pm.getPatientList()) >= totalBeds) {
            System.out.println("Error: Ward is full! Cannot allocate bed.");
            return false;
        }

        // Verify if selected bed code is valid inside 4x5 grid
        if (!isValidBedCode(bedId)) {
            System.out.println("Error: Invalid Bed ID. Must be B01 - B20.");
            return false;
        }

        // Verify if bed is already taken by another patient
        if (isBedOccupied(bedId, pm.getPatientList())) {
            System.out.println("Error: Bed " + bedId + " is already occupied.");
            return false;
        }

        // Assign bed and default Ward 1
        inpatient.setBedNumber(bedId.toUpperCase());
        inpatient.setWardNumber("Ward 1");
        System.out.println("Bed " + bedId.toUpperCase() + " successfully allocated to Patient " + patientId);
        return true;
    }

    // Releases a bed when an Inpatient gets discharged
    public boolean releaseBed(String patientId, PatientManagement pm) {
        Patient p = pm.searchPatient(patientId);

        if (p == null) {
            System.out.println("Error: Patient ID not found.");
            return false;
        }

        if (p instanceof Inpatient) {
            Inpatient inpatient = (Inpatient) p;
            if (inpatient.getBedNumber() == null || inpatient.getBedNumber().isEmpty()) {
                System.out.println("Error: Patient does not have an assigned bed.");
                return false;
            }
            String releasedBed = inpatient.getBedNumber();
            inpatient.setBedNumber(null);
            inpatient.setWardNumber(null);
            System.out.println("Bed " + releasedBed + " released successfully for Patient " + patientId);
            return true;
        }

        System.out.println("Error: Selected patient is not an Inpatient.");
        return false;
    }

    // Helper method: Checks if a bed is occupied
    public boolean isBedOccupied(String bedId, List<Patient> patientList) {
        for (Patient p : patientList) {
            if (p instanceof Inpatient) {
                Inpatient inp = (Inpatient) p;
                if (bedId.equalsIgnoreCase(inp.getBedNumber())) {
                    return true;
                }
            }
        }
        return false;
    }

    // Helper method: Validates if bed exists in grid layout
    private boolean isValidBedCode(String bedId) {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 5; col++) {
                if (bedLayout[row][col].equalsIgnoreCase(bedId)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Returns total count of occupied beds
    public int getOccupiedBedCount(List<Patient> patientList) {
        int count = 0;
        for (Patient p : patientList) {
            if (p instanceof Inpatient) {
                Inpatient inp = (Inpatient) p;
                if (inp.getBedNumber() != null && !inp.getBedNumber().isEmpty()) {
                    count++;
                }
            }
        }
        return count;
    }
    }
