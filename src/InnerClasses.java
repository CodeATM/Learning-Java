abstract class OuterClass {

    int age;

    public abstract  void show();
//    static class InnerClass {
//        public void config () {
//            System.out.println("in config");
//        }
//    }
}

// Static can only be used for inner class and nou outer class

public class InnerClasses {
    public static void main(String[] args) {

        OuterClass obj = new OuterClass() {
            public void show() {
                System.out.println("In inner show...");
            }
        };

        obj.show();



//        OuterClass.InnerClass obj1 = new OuterClass.InnerClass();
//
//        obj1.config();
    }
}
