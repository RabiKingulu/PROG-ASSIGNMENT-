import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

// JUnit 5 unit tests covering Feature 5 requirements
public class HospitalSystemTest {

    private PatientManagement patientManager;
    private BedManagement bedManager;

    @BeforeEach
    public void setUp() {
        patientManager = new PatientManagement();
        bedManager = new BedManagement();
    }

    // Test 1: Register a patient
    @Test
    public void testRegisterPatient() {
        Patient p = new Patient("P101", "John", "Doe", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        boolean registered = patientManager.registerPatient(p);
        assertTrue(registered);
        assertNotNull(patientManager.searchPatient("P101"));
    }

    // Test 2: Search for a patient
    @Test
    public void testSearchPatient() {
        Patient p = new Patient("P102", "Jane", "Smith", 25, "Female", "Fever", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
        Patient found = patientManager.searchPatient("P102");
        assertNotNull(found);
        assertEquals("Jane", found.getFirstName());
    }

    // Test 3: Update patient details
    @Test
    public void testUpdatePatient() {
        Patient p = new Patient("P103", "Alex", "Jones", 40, "Male", "Cough", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
        boolean updated = patientManager.updatePatient("P103", "Recovered", 41);
        assertTrue(updated);
        assertEquals("Recovered", p.getMedicalCondition());
        assertEquals(41, p.getAge());
    }

    // Test 4: Delete a patient
    @Test
    public void testDeletePatient() {
        Patient p = new Patient("P104", "Sam", "Brown", 50, "Male", "Checkup", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p);
        boolean deleted = patientManager.deletePatient("P104");
        assertTrue(deleted);
        assertNull(patientManager.searchPatient("P104"));
    }

    // Test 5: Prevent duplicate Patient IDs
    @Test
    public void testPreventDuplicatePatientId() {
        Patient p1 = new Patient("P105", "Mark", "Taylor", 35, "Male", "Asthma", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P105", "Duplicate", "User", 20, "Female", "None", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p1);
        boolean registeredDuplicate = patientManager.registerPatient(p2);
        assertFalse(registeredDuplicate);
    }

    // Test 6: Allocate a bed to an Inpatient
    @Test
    public void testAllocateBed() {
        Inpatient inp = new Inpatient("P106", "Chris", "Evans", 32, "Male", "Surgery", PatientCategory.INPATIENT, null, null);
        patientManager.registerPatient(inp);
        boolean allocated = bedManager.allocateBed("P106", "B01", patientManager);
        assertTrue(allocated);
        assertEquals("B01", inp.getBedNumber());
    }

    // Test 7: Release a bed
    @Test
    public void testReleaseBed() {
        Inpatient inp = new Inpatient("P107", "Bruce", "Banner", 45, "Male", "Observation", PatientCategory.INPATIENT, null, null);
        patientManager.registerPatient(inp);
        bedManager.allocateBed("P107", "B02", patientManager);
        boolean released = bedManager.releaseBed("P107", patientManager);
        assertTrue(released);
        assertNull(inp.getBedNumber());
    }

    // Test 8: Prevent allocating an already occupied bed
    @Test
    public void testPreventAllocatingOccupiedBed() {
        Inpatient inp1 = new Inpatient("P108", "Tony", "Stark", 48, "Male", "Cardiac", PatientCategory.INPATIENT, null, null);
        Inpatient inp2 = new Inpatient("P109", "Steve", "Rogers", 100, "Male", "Rest", PatientCategory.INPATIENT, null, null);
        patientManager.registerPatient(inp1);
        patientManager.registerPatient(inp2);

        bedManager.allocateBed("P108", "B03", patientManager);
        boolean doubleBooked = bedManager.allocateBed("P109", "B03", patientManager);
        assertFalse(doubleBooked);
    }

    // Test 9: Prevent bed allocation when ward is full (20/20 capacity)
    @Test
    public void testPreventBedAllocationWhenFull() {
        // Fill all 20 beds B01 to B20
        for (int i = 1; i <= 20; i++) {
            String id = "P" + (200 + i);
            String bedCode = String.format("B%02d", i);
            Inpatient inp = new Inpatient(id, "Patient", "Num" + i, 20, "Male", "Condition", PatientCategory.INPATIENT, null, null);
            patientManager.registerPatient(inp);
            bedManager.allocateBed(id, bedCode, patientManager);
        }

        // Attempt 21st allocation
        Inpatient extraInpatient = new Inpatient("P999", "Extra", "Patient", 22, "Female", "Overflow", PatientCategory.INPATIENT, null, null);
        patientManager.registerPatient(extraInpatient);
        boolean result = bedManager.allocateBed("P999", "B01", patientManager);

        assertFalse(result);
    }

    // Test 10: Sort patients by surname or Patient ID
    @Test
    public void testSortPatients() {
        Patient p1 = new Patient("P200", "B", "Zebra", 30, "Male", "Flu", PatientCategory.OUTPATIENT);
        Patient p2 = new Patient("P100", "A", "Apple", 25, "Female", "Cold", PatientCategory.OUTPATIENT);
        patientManager.registerPatient(p1);
        patientManager.registerPatient(p2);

        // Sort by Last Name
        patientManager.sortByLastName();
        assertEquals("Apple", patientManager.getPatientList().get(0).getLastName());

        // Sort by Patient ID
        patientManager.sortByPatientId();
        assertEquals("P100", patientManager.getPatientList().get(0).getPatientId());
    }
                                       }
