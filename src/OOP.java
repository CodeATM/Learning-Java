class Calculator {
    int a;

    public int add(int n1, int n2) {

        int r = n1 + n2;
        return r;
    }
}

class Computer {
    public void playMucic() {
        System.out.println("playing music......");
    }

    public String getMeAPen(int cost) {

        if (cost < 10) {
            return "Alice";
        } else {
            return "Nothing";
        }

    }
}


public class OOP {
    public static void main(String[] args) {
        int n1 = 3;
        int n2 = 4;
        Calculator cal = new Calculator();

        int result = cal.add(n1, n2);
        System.out.println(result);

        Computer com = new Computer();

        com.playMucic();
        String str = com.getMeAPen(6);
        System.out.println(str);
    }
}
