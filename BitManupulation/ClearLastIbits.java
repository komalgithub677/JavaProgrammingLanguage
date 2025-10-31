public class ClearLastIbits {
    public static int ClearIbits(int n, int i) {
        int bitmask = (~0) << i;
        return n & bitmask;
    }

    public static void main(String args[]) {
        System.out.println(ClearIbits(15, 2));
    }

}
