package Functions;

public class IsPrime {
    // public static boolean IsPrime(int n) {
    // // corner cases
    // if (n % 2 == 0) {
    // return false;
    // }

    // for (int i = 2; i <= n - 1; i++) {
    // if (n % i == 0) {
    // return false;
    // }
    // }
    // return true;
    // }

    // public static void main(String[] args) {
    // System.out.println(IsPrime(3));
    // }

    // }

    public static boolean isPrime(int n) {

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }

        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(4));
    }
}
