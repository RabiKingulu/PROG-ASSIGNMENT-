import java.util.List;
//Generates ward statistics and patient/bed reports for administrative staff
public class Report {
	//Displays comprehensive ward report including occupancy metrics
	public void generateWardReport(PatientManagement pm,BedManagement bm){
		List<Patient>list = pm.getPatientList();
		int totalPatients = list.size();
		int occupiedBeds = bm.getOccupiedBedCount(list);
		int totalBeds = 20;
		int availableBeds = totalBeds - occupiedBeds;
		//Calculate percentage avoiding division b6 zero
		double occupancyPercentage = ((double) occupiedBeds / totalBeds) * 100;

        System.out.println("\n=================================");
        System.out.println("      MEDICARE HOSPITAL REPORT    ");
        System.out.println("=================================");
        System.out.println("Total Registered Patients : " + totalPatients);
        System.out.println("Total Occupied Beds       : " + occupiedBeds + " / " + totalBeds);
        System.out.println("Total Available Beds      : " + availableBeds);
        System.out.printf("Ward Occupancy Rate       : %.2f%%\n", occupancyPercentage);
        System.out.println("=================================");

        // List registered patients
        pm.displayAllPatients();

        // List bed breakdown
        bm.displayOccupiedBeds(list);
        bm.displayAvailableBeds(list);
    }	
}
