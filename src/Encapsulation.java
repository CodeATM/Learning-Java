class Human {
    private int age = 11;
    private String name = "Timmy";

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


public class Encapsulation {
    public static void main(String[] args) {
        Human hum = new Human();
        hum.setAge(21);
        hum.setName("Timmy");

        System.out.println(hum.getName() + " " + hum.getAge());
    }
}
