import java.util.ArrayList;// All Jack

public class Doctor extends Person {
	private final ArrayList<Shot> shots = new ArrayList<>(); // Jack
	private final ArrayList<Patient> patients = new ArrayList<>();

	public Doctor (String name) {
		super(name);
	}

	public void acquireShot (String type) {
		shots.add(new Shot(type, 5));
	}
	
	Shot administerShot (String type) {
		Shot temp = null;
		for (Shot shot : this.shots) {
			if (shot.disease.equalsIgnoreCase(type)) {
				temp = shot;
			}
		}
		if (temp == null) {
			acquireShot(type);
			temp = administerShot(type);
		}
		return temp;
	}

	void assignPatient (Patient guy) {
		patients.add(guy);
	}

	public void treatPatients () {
		for (Patient patient : patients) {
			patient.getShot(this.administerShot(patient.getNeededShot()));
		}
	}
}