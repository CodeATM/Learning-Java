enum Devices {
    MackBook(2000), XPS(2200), Surface;

    Devices(int price) {
        this.price = price;
    }

    private Devices() {
        price = 500;
    }

    private int price;

    public int getPrice() {
        return price;
    }

    public Devices setPrice(int price) {
        this.price = price;
        return this;
    }
}


public class Enumss {
    public static void main(String[] args) {
//        Devices devi = Devices.Surface;

//        Devices newPrice = Devices.Surface.setPrice(3000);

//        System.out.println(new);

//        System.out.println(newPrice);
        for (Devices d : Devices.values()) {
            System.out.println(d + " : " + d.getPrice());
        }
//
//        System.out.println(devi + " ;" + devi.getPrice());
    }
}
