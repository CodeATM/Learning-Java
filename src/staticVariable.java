class Mobile {
    String Brand;
    int price;
    static String name;

    public void show() {
        System.out.println(Brand + " " + name);
    }

    public static void show1 (Mobile obj1) {
        System.out.println(obj1.Brand + " " + name);
    }
}

public class staticVariable {
    public static void main(String[] args) {
        Mobile obj1 = new Mobile();
        Mobile.name = "smartphone";
        obj1.Brand = "Apple";
        obj1.price = 1500;

        Mobile obj2 = new Mobile();
        Mobile.name = "smart";
        obj2.Brand = "Samsung";
        obj2.price = 1700;


        obj2.show();
        obj1.show();
        Mobile.show1(obj1);
    }
}
