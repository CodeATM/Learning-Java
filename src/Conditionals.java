public class Conditionals {
    public static void main(String[] args) {
        int age = -1;

        if (age >= 18) {
            System.out.println("this is true");
        } else if (age < 0) {
            System.out.println("You have not been born yet");
        } else {
            System.out.println("this is false");
        }

//trinary operator

        int num = 4;
        int result = 0;
        result = num%2==0? 10 : 20;

        System.out.println(result);

//        switch statement

        int day = 7;
        int dayTwo = 2;

        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednessday");
                break;
            default:
                System.out.println("Enter a valid number");

        }

    }
}
