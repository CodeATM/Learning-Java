public class TypeCasting {
    public static void main(String[] args) {

        int b = 300;
        byte n = (byte) b;

        float k = 2.4f;

        int t = (int) k;
        System.out.println(t);
        System.out.println(n);

//        conversion is automatic conversion, casting is explicit casting

        byte a = 40;
        byte u = 30;

        int result = a * u;

        System.out.println(result);
//        Type promotion

    }
}
