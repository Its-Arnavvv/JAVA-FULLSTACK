interface Test {
	//int x;// error
	int y =11;
	void display();
}

class interface_1 implements Test {
 public void display () {
	 System.out.println("jhdshbs");
 }
 public static void main(String[] args) {
	interface_1 obj1 =new interface_1 ();
 Test obj2 = new interface_1 ();
 
 obj1.display();
 obj2.display();
}
}

