interface Inter {
    void Inter1();

    void Inter2();
}

interface X extends Inter {

}

class BI implements X{

    public void Inter1() {
        System.out.println("in One");
    }


    public void Inter2() {
        System.out.println("in two");
    }
}

public class interfaces {
    public static void main(String[] args) {
        BI obj = new BI();

        obj.Inter1();
        obj.Inter2();

    }
}

