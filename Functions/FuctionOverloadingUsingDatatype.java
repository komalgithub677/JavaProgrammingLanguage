package Functions;

public class FuctionOverloadingUsingDatatype {
    public static int sum(double d, double e) {
        return (int) (d + e);
    }

    public static float sum(float d, float e) {
        return d + e;
    }

    public static void main(String[] args) {
        System.out.println(sum(2, 5));
        System.out.println(sum(3.4, 5.6));

    }

    {

    }
}
