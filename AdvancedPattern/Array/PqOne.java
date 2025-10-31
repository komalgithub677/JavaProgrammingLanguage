package Array;

public class PqOne {
    public static boolean PqOne(int numbers[]) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] == numbers[j]) {
                    return true;

                }

            }
        }
        return false;

    }

    public static void main(String[] args) {
        int numbers[] = { 4, 5, 6, 8, 7 };

        System.out.println(PqOne(numbers));
    }
}
