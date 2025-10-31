public class CountSetsBitInNUmber {

    public static void CountSetsBitInNUmber(int n) {
        int count = 0;
        while (n > 0) {
            if ((n & 1) != 0) {
                count++;
            }
            n = n >> 1;
        }
    }

    public static void main(String[] args) {

    }

}
