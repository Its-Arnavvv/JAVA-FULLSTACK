package Demo2;

class A {
    int x = 11; // Instance variable

    static {
        int x = 11; // Local variable
        System.out.println(x); // Static block
    }
}

class B extends A { // Inheritance

    static int x = 21; // Static variable

    void display() {
        System.out.println(super.x); // super keyword
        System.out.println(x);
    }
}

class C extends B { // Multilevel inheritance

    int x = 31; // Variable hiding

    static void display1() { // Static method
        int x = 41;
        System.out.println(x);
    }

    public static void main(String[] Args) {

        C obj1 = new C(); // Object creation
        obj1.display();   //q Method calling

        System.exit(0);   // Program termination

        A obj2 = new A();
        System.out.println(obj2.x);
    }
}
