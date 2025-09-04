class AC {
    public void show() {
        System.out.println("in A show");
    }
}
class BC extends AC {
    public void show2() {
        System.out.println("in B show");
    }
}

public class UpandDownCasting {
    public static void main(String[] args) {
        AC obj  = new BC();

        obj.show();

        BC obj1 = (BC) obj;
        obj1.show2();
    }
}
