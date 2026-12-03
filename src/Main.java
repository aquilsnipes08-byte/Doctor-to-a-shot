class Main {
	public static void main(String[] args) { //Jack
		Patient chell = new Patient("Chell");//AJ
		chell.setShotNeeded("Flu");//AJ
		chell.setApprovedForShot(true);//Jack
		chell.greetDoctor();//Jack
		
		Doctor drFreeman = new Doctor("Freeman");//Jack
		drFreeman.assignPatient(chell);

		drFreeman.acquireShot("Flu");//AJ
		chell.getShot(drFreeman.administerShot("Flu"));//Jack
		chell.waveGoodbye();//Jack
	}
}