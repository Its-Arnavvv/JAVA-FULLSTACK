package basics;

public class Main_method_cases {

}

class Case1 {
	public static void main(String[] args) {
		for (int i = 0; i < args.length; i++) {
			System.out.println(args[i]);
		}
			
		}
	}

class Case2 {
	public static void main(String[] args) {
		System.out.println(args[0]+args[1]);
	}
}

//args[0] = "Hello"
//args[1] = "India"

//Both words are treated as separate arguments.


class Case3 {

    public static void main(String[] args) {

        System.out.println(args[0]);

        // This statement prints the first argument.
    }
}
class Case4 {
	public static void main(String[] args) {
		String []arr= {"p","q","r"};
		args=arr;
		for (String x : arr) {
			System.out.println(x);
		}
	}
}
