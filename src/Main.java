import java.util.ArrayList;
import java.util.Arrays;

class Main {
	static ArrayList<String> programArgs;

	public static void main(String[] args) { //Jack
		// important for debug
		programArgs = new ArrayList<>(Arrays.asList(args));

		Patient chell = new Patient("Chell");//AJ
		chell.setShotNeeded("Flu");//AJ
		chell.setApprovedForShot(true);//Jack
		chell.greetDoctor();//Jack

		Doctor drFreeman = new Doctor("Freeman");//Jack
		drFreeman.assignPatient(chell);

		drFreeman.acquireShot("Flu");//AJ
		chell.getShot(drFreeman.administerShot("Flu"));//Jack
		chell.waveGoodbye();//Jack

		System.out.println(drFreeman);

		Shot fluShot = new Shot("FLU", 5);
		System.out.println(fluShot);
	}

	public static void debugPrint (Object obj) {
		if (Main.programArgs.contains("--debug")) {
		    System.out.println("debug: " + obj.toString());
		}
	}

	public static void debugPrint (int num) {
		debugPrint("%d".formatted(num));
	}
}