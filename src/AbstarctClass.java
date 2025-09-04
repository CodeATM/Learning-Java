abstract class Car {

    public abstract void Drive();

    public abstract void Fly();

    public void playMusic() {
        System.out.println("play music.....");
    }
}

// You can create object of concrete call and not abstract class

class Benz extends Car {
    public void Drive() {
        System.out.println("Let drive a car.....");
    }

    public void Fly() {
        System.out.println("Let fly a car.....");
    }
}


public class AbstarctClass {
    public static void main(String[] args) {
        Car obj = new Benz();

        obj.Drive();
        obj.Fly();

    }
}
