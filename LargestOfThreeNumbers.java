import java.util.*;

public class LargestOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int C = sc.nextInt();

        if (A >= B && A >= C) {
            System.out.println("A is larger");
        } else if (B >= B) {
            System.out.println("larger is B");
        } else {
            System.out.println("C is larger");
        }
    }

}
