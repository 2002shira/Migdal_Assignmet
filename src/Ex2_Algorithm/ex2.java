package Ex2_Algorithm;

public class ex2 {

    public static void main(String[] args) {
        int[] arr = {3, 4, 5, 2, 4, 6, 1, 2, 1, 3, 4, 5};
        int[] arr1 = {10, 12, 11, 13, 15, 14, 16, 17, 18, 9, 10};

        findAndPrintIncreasingSubarrays(arr1);
    }



    public static void findAndPrintIncreasingSubarrays(int[] arr) {
        if (arr.length < 2) return;

        int start = 0;

        for (int i = 1; i <= arr.length; i++) {
            if (i == arr.length || arr[i] <= arr[i - 1]) {
                if (i - start > 1) {
                    printSubarray(arr, start, i - 1);
                }
                start = i;
            }
        }
    }

    private static void printSubarray(int[] arr, int start, int end) {
        System.out.print("[");
        for (int i = start; i <= end; i++) {
            System.out.print(arr[i]);
            if (i != end) System.out.print(", ");
        }
        System.out.println("]");
    }
}
