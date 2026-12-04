import java.util.ArrayList;// All Jack

class Doctor extends Person {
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

	@Override
	public String toString () {
		StringBuilder wip = new StringBuilder(super.toString());
		wip.append(" {\n\tshots: [\n");
		for (Shot shot : this.shots) {
			wip.append("\t\t");
			wip.append(shot.toString());
			wip.append(",\n");
		}
		wip.append("\t]\n");
		wip.append("\tpatients: [\n");
		for (Patient patient : this.patients) {
			wip.append("\t\t");
			wip.append(patient.toString());
			wip.append(",\n");
		}
		wip.append("\t]\n}");
		
		return wip.toString();
	}
}