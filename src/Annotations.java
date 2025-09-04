class ab {
    public static void showTheDataThatBelongstoThisClass() {
        System.out.println("in a show...");
    }
}

class cb extends ab {
    public static void showTheDataThatBelongstoThisClass() {
        System.out.println("in b show...");
    }
}


public class Annotations {
    public static void main(String[] args) {
        cb obj = new cb();

        obj.showTheDataThatBelongstoThisClass();
    }
}
