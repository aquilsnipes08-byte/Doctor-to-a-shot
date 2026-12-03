class Patient extends Person {
	private String shotNeeded;
	private String name;
	private Boolean approvedForShot;



	void greetDoctor() {
		System.out.println(getName() + " Please come to the doctor");
	}

	public void getShot(Shot whichShot) {

		if (getShotNeeded().equalsIgnoreCase(whichShot.getDisease()) && getApprovedForShot()) {
			System.out.println(getName() + " got " + whichShot.getDisease() + " shot " );
			whichShot.cureDisease();
		} else {
			System.out.println(getName() + " NOT approved for  shot " + whichShot.getDisease());
		}
	}

	public String getNeededShot () {
		return shotNeeded;
	}
	
	void waveGoodbye() {
		System.out.println(getName() + " Have a good day! ");
	}//AJ


	public String getShotNeeded() {
		return shotNeeded;
	}

	public void setShotNeeded(String shotNeeded) {
		this.shotNeeded = shotNeeded;
	}

	 public String getName() {
		 return name;
	 }

	// public void setName(String name) {
	// 	this.name = name;
	// }

	 public Boolean getApprovedForShot() {
		 return approvedForShot;
	 }

	 public void setApprovedForShot(Boolean approvedForShot) {
		 this.approvedForShot = approvedForShot;
	 }

	 Patient(String name) {
		super(name);
	 }
}