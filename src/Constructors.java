class Human2 {
    private int age;
    private String name;

    public Human2(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public Human2() {

    }
//    public Human2() {
//        age = 12;
//        name = "John";
//    }
//
//    public Human2 (int age, String name) {
//        this.age = age;
//        this.name = name;
//    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}

public class Constructors {
    public static void main(String[] args) {
        Human2 hum = new Human2();
        Human2 hum2 = new Human2("joy",18);
//        hum.setAge(21);
//        hum.setName("Timmy");

        System.out.println(hum.getName() + " " + hum.getAge());
//        System.out.println(hum2.getName() + " " + hum2.getAge());
    }
}
