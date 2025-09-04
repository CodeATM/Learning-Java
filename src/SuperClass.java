
class A extends Object {
    public A() {
        System.out.println("in A...");
    }

    public A (int a) {
        super();
        System.out.println("in A int...");
    }
}

class B extends A {
    public B(){
        super(5);
        System.out.println("in B...");
    }

    public B(int b) {
        System.out.println("in B int...");
    }
}


public class SuperClass {
    public static void main(String[] args) {
        B obj = new B();
    }
}
