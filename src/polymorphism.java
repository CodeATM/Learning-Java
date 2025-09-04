class AA {
    public void show() {
        System.out.println("in a show...");
    }
}

class BA extends AA {
    public void show() {
        System.out.println("in B show....");
    }
}

public class polymorphism {
    public static void main(String[] args) {
        AA obj = new AA();
        obj.show();
        obj = new BA();

        obj.show();

    }
}
