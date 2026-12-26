
public class Base {
	private void fun() {
		System.out.println("Base class");
	}
	static void Gun() {
		System.out.println("Base class");
	}
}
class Derived extends Base {
	private void fun() {
		System.out.println("Derived class");
	}
	static void Gun() {
		System.out.println("Derived class");
	}
	public static void main (String []Args) {
		Base obj1 = new Derived();
		obj1.Gun();
		Base.Gun();
		Derived.Gun();
	}
}