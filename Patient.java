public class Patient {
	private String patientID;
	private String firstName;
	private String lastName;
	private int age;
	private String gender;
	private String medicalCondition;
	private PatientCategory category;
	
	//Parameterized constructor to intialize a patient object
	public Patient(String patientID,String firstName,String lastName,int age,String gender,String medicalConditions,PatientCategory catergory){
		this.patientID = patientID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
		this.gender = gender;
		this.medicalCondition = medicalConditions;
		this.category = category;
		
	} 
	    //Getters and setters
     public String getPatientId() { 
        return patientID; 
    }

    public void setPatientId(String patientId) { 
        this.patientID = patientId; 
    }

    public String getFirstName() { 
        return firstName; 
    }

    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    }

    public String getLastName() { 
        return lastName; 
    }

    public void setLastName(String lastName) { 
        this.lastName = lastName; 
    }

    public int getAge() { 
        return age; 
    }

    public void setAge(int age) { 
        this.age = age; 
    }

    public String getGender() { 
        return gender; 
    }

    public void setGender(String gender) { 
        this.gender = gender; 
    }

    public String getMedicalCondition() { 
        return medicalCondition; 
    }

    public void setMedicalCondition(String medicalCondition) { 
        this.medicalCondition = medicalCondition; 
    }

    public PatientCategory getCategory() { 
        return category; 
    }

    public void setCategory(PatientCategory category) { 
        this.category = category; 
    }

    /**
     * Prints patient details to the console.
     * Can be overridden by child classes (like Inpatient).
     */
    public void displayDetails() {
        System.out.println("ID: " + patientID + 
                           " | Name: " + firstName + " " + lastName +
                           " | Age: " + age + 
                           " | Gender: " + gender +
                           " | Condition: " + medicalCondition + 
                           " | Category: " + category);
		}
}
