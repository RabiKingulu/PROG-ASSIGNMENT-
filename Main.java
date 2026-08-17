import java.util.Scanner;

// Main console application running the hospital menu loop
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientManagement patientManager = new PatientManagement();
        BedManagement bedManager = new BedManagement();
        Report reportManager = new Report();

        boolean running = true;

        while (running) {
            System.out.println("\n=================================");
            System.out.println(" MEDICARE HOSPITAL ADMISSION SYSTEM ");
            System.out.println("=================================");
            System.out.println("1. Register New Patient");
            System.out.println("2. Search Patient by ID");
            System.out.println("3. Update Patient Details");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Display Ward Bed Layout (4x5)");
            System.out.println("7. Allocate Bed to Inpatient");
            System.out.println("8. Release Bed");
            System.out.println("9. Generate Ward Reports");
            System.out.println("10. Exit");
            System.out.print("Enter choice (1-10): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    // Register Patient
                    System.out.print("Enter Patient ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter First Name: ");
                    String fname = scanner.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lname = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = Integer.parseInt(scanner.nextLine());

                    System.out.print("Enter Gender: ");
                    String gender = scanner.nextLine();

                    System.out.print("Enter Medical Condition: ");
                    String condition = scanner.nextLine();

                    System.out.println("Select Category: 1. INPATIENT  2. OUTPATIENT  3. EMERGENCY");
                    int catChoice = Integer.parseInt(scanner.nextLine());

                    PatientCategory category = PatientCategory.OUTPATIENT;
                    if (catChoice == 1) category = PatientCategory.INPATIENT;
                    else if (catChoice == 3) category = PatientCategory.EMERGENCY;

                    if (category == PatientCategory.INPATIENT) {
                        Inpatient newInpatient = new Inpatient(id, fname, lname, age, gender, condition, category, null, null);
                        patientManager.registerPatient(newInpatient);
                    } else {
                        Patient newPatient = new Patient(id, fname, lname, age, gender, condition, category);
                        patientManager.registerPatient(newPatient);
                    }
                    break;

                case 2:
                    // Search Patient
                    System.out.print("Enter Patient ID to search: ");
                    String searchId = scanner.nextLine();
                    Patient p = patientManager.searchPatient(searchId);
                    if (p != null) {
                        p.displayDetails();
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 3:
                    // Update Patient
                    System.out.print("Enter Patient ID to update: ");
                    String updateId = scanner.nextLine();
                    System.out.print("Enter New Medical Condition: ");
                    String newCond = scanner.nextLine();
                    System.out.print("Enter New Age: ");
                    int newAge = Integer.parseInt(scanner.nextLine());
                    patientManager.updatePatient(updateId, newCond, newAge);
                    break;

                case 4:
                    // Delete Patient
                    System.out.print("Enter Patient ID to delete: ");
                    String deleteId = scanner.nextLine();
                    patientManager.deletePatient(deleteId);
                    break;

                case 5:
                    // Display All Patients
                    patientManager.displayAllPatients();
                    break;

                case 6:
                    // Display Layout
                    bedManager.displayWardLayout();
                    break;

                case 7:
                    // Allocate Bed
                    System.out.print("Enter Inpatient ID: ");
                    String allocId = scanner.nextLine();
                    System.out.print("Enter Bed Code (e.g. B01): ");
                    String bedCode = scanner.nextLine();
                    bedManager.allocateBed(allocId, bedCode, patientManager);
                    break;

                case 8:
                    // Release Bed
                    System.out.print("Enter Inpatient ID releasing bed: ");
                    String relId = scanner.nextLine();
                    bedManager.releaseBed(relId, patientManager);
                    break;

                case 9:
                    // Ward Report
                    reportManager.generateWardReport(patientManager, bedManager);
                    break;

                case 10:
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid option. Choose between 1 and 10.");
            }
        }
        scanner.close();
    }
            }
