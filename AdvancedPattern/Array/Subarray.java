package Array;

public class Subarray {
    public static void Subarray(int numbers[]) {
        int sum = 0;
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        int ts = 0;
        for (int i = 0; i < numbers.length; i++) {
            int start = i;
            for (int j = i; j < numbers.length; j++) {
                int end = j;
                sum = 0;
                for (int k = start; k <= end; k++) {
                    System.out.print(numbers[k] + " ");
                    sum = sum + numbers[k];
                    if (sum > largest) {
                        largest = sum;

                    }
                    if (sum < smallest) {
                        smallest = sum;

                    }

                }
                System.out.println();
                System.out.println("sum is: " + sum);
                // System.out.println("Smallest value is: " + sum);

            }

            System.out.println();

        }
        System.out.println("ts" + ts);
        System.out.println("largest value is: " + largest);
        System.out.println("smallest value is: " + smallest);

    }

    public static void main(String[] args) {
        int numbers[] = { 2, 4, 6, 8, 10 };
        Subarray(numbers);
    }
}
