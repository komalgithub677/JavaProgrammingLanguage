package ConditionalStatement.SORTING;

public class SortingPq1 {
    public static void SortingPq1(int arr[]) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    // swap
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void printarr(int arr[]) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int arr[] = { 4, 3, 6, 7, 8, 2, 1 };
        SortingPq1(arr);
        printarr(arr);
    }
}
