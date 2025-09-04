import java.util.Random;

public class Rad {
    public static void main(String[] args) {
        Random random = new Random();

        int number;
        double flot;

        number = random.nextInt(1,7);

        flot = random.nextDouble();
        System.out.println(number);
        System.out.println(flot);



    }
}
