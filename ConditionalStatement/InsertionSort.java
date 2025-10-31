package ConditionalStatement;

public class InsertionSort {
    public static void InsertionSort(int arr[]) {
        for (int i = 1; i <= arr.length; i++) {
            int curr = arr[i];
            int prev = i - 1;
            // fnd out correct position to insert
            while (prev >= 0 && arr[prev] > curr) {
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = arr[curr];
        }
    }

    // insertion sort

    public static void main(String[] args) {
        int arr[] = { 9, 3, 6, 5, 8, 7, 2 };
        InsertionSort(arr);
    }

}
