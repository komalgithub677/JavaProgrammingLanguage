import java.util.*;

public class EvenOdd {
    public static void oddOrEven(int n) {
        int bitmask = 0;
        if ((n & bitmask) == 0) {
            System.out.println("numbers even");
        } else {
            System.out.println("Number is odd");
        }

    }

    public static void main(String[] args) {
        oddOrEven(3);
        oddOrEven(11);
        oddOrEven(4);
    }

}
