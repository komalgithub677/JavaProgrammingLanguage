import java.util.*;

public class C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        do {
            int n = sc.nextInt();
            System.out.println("Enter your number");
            if (n % 10 == 0) {
                continue;
            }
            System.out.println("number was" + n);

        } while (true);

    }

}
