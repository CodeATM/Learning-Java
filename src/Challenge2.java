import java.util.Scanner;

public class Challenge2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
          double principal;
          double rate;
          int time;
          double amount;
          int years;


        System.out.println("Enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.println("Enter the intrest rate(in %): ");
        rate = scanner.nextDouble();

        System.out.println("Enter the time: ");
        time = scanner.nextInt();

        System.out.println("Enter the  amount of years: ");
        years = scanner.nextInt();

        amount= principal * Math.pow(1 + rate / time, time * years);

        System.out.println(amount);
        scanner.close();
    }
}
