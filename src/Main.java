class Main {
	public static void main(String[] args) { //Jack
		Doctor drFreeman = new Doctor("Freeman");//Jack

		Patient chell = new Patient();//AJ
		chell.setName("Chell");//AJ
		chell.setShotNeeded("Flu");//AJ
		chell.setApprovedForShot(true);//Jack
		chell.greetDoctor();//Jack

		drFreeman.acquireShot("Flu");//AJ
		chell.getShot(drFreeman.administerShot("Flu"));//Jack
		chell.waveGoodbye();//Jack
	}
}