abstract class Person {
	protected final String name;

	String getName () {
		return this.name;
	}

	Person (String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		StringBuilder wip = new StringBuilder();
		Class klass = this.getClass();
		Main.debugPrint(klass);
		String classname = klass.getName();
		Main.debugPrint(classname);
		while (klass != Object.class) {
			Main.debugPrint(klass);
			Main.debugPrint(classname);
			String temp = "%s >> ".formatted(classname);
			wip.insert(0, temp);
			klass = klass.getSuperclass();
			classname = klass.getName();
		}
		wip.append(this.name);
		return wip.toString();
	}
}