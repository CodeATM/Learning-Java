interface Device {
    void Code();
}

class Desktop implements Device {
    public void Code() {
        System.out.println("Code on a deskTop");
    }
}

class Laptop implements Device {
    public void Code() {
        System.out.println("Code on a lapTop");
    }
}

class Develop {
    public void develop(Device device) {
        device.Code();
    }
}

public class instanceSenerio {
    public static void main(String[] args) {
        Develop dev = new Develop();
        Device desktop = new Desktop();
        Device laptop = new Laptop();

        dev.develop(desktop);
        dev.develop(laptop);
    }
}
