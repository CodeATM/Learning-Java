import inheritance.Color;
class Calculator2 {
    public int add(int n1, int n2) {
        return n1 + n2;
    }

    public int sub(int n1, int n2) {
        return n1 - n2;
    }
}

class AdvanceCalculator extends Calculator2 {
    public int multi(int n1, int n2) {
        return n1 * n2;
    }
}

class ColorCalculator extends Color {
    public int multi(int n1, int n2) {
        return n1 * n2;
    }
}



public class inheritance {
    public static void main(String[] args) {
        VeryAdvanceCalc obj = new VeryAdvanceCalc();
        int r1 = obj.add(2, 6);
        int r2 = obj.multi(3, 8);
        double r3 = obj.power(4, 3);
        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);
    }
}
