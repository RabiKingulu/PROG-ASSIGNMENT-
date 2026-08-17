//Inpatient class extending Patient
public class Inpatient extends Patient {
	//Additional attributes for inpatients
	private String wardNumber;
	private String bedNumber;
	//Constructor using super() to intialize inherited attributes
	public Inpatient(String patientId, String firstName, String lastName, int age, String gender, String medicalCondition, PatientCategory category, String wardNumber, String bedNumber){
		super(patientId, firstName, lastName, age, gender, medicalCondition, category);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    // Getters and Setters
    public String getWardNumber() {
        return wardNumber;
    }

    public void setWardNumber(String wardNumber) {
        this.wardNumber = wardNumber;
    }

    public String getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }

    // Overriding displayDetails to include ward and bed numbers
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Ward: " + wardNumber + " | Bed: " + bedNumber);
    }
}   
