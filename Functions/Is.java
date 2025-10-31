package Functions;

public class Is {
    public static void PrimesInRange(int n) {
        for (int i = 2; i <= n; i++) {
            if (IsPrime(i)) {// true
                System.out.println(i +"");
            }
        }
        System.out.println();
    }

}
