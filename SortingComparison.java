
import java.util.Random;

public class SortingComparison {

    // Bubble Sort
    static void bubbleSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - i - 1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
    }

    // Merge Sort
    static void mergeSort(int[] a, int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;

            mergeSort(a, left, mid);
            mergeSort(a, mid + 1, right);

            merge(a, left, mid, right);
        }
    }

    // Merge method
    static void merge(int[] a, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];

        int i = left;
        int j = mid + 1;
        int k = 0;

        while (i <= mid && j <= right) {
            if (a[i] <= a[j]) {
                temp[k++] = a[i++];
            } else {
                temp[k++] = a[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = a[i++];
        }

        while (j <= right) {
            temp[k++] = a[j++];
        }

        for (i = 0; i < temp.length; i++) {
            a[left + i] = temp[i];
        }
    }

    // Quick Sort
    static void quickSort(int[] a, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(a, low, high);

            quickSort(a, low, pivotIndex - 1);
            quickSort(a, pivotIndex + 1, high);
        }
    }

    // Partition method
    static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (a[j] <= pivot) {
                i++;

                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }

        int temp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = temp;

        return i + 1;
    }

    // Check whether array is sorted
    static boolean isSorted(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] > a[i + 1]) {
                return false;
            }
        }

        return true;
    }

    // Main method
    public static void main(String[] args) {

        int size = 5000;

        int[] original = new int[size];

        Random random = new Random(42);

        // Generate random numbers
        for (int i = 0; i < size; i++) {
            original[i] = random.nextInt(100000);
        }

        // Create identical copies
        int[] bubble = original.clone();
        int[] merge = original.clone();
        int[] quick = original.clone();

        // Measure Bubble Sort
        long start = System.nanoTime();

        bubbleSort(bubble);

        long end = System.nanoTime();

        double bubbleTime = (end - start) / 1_000_000.0;

        // Measure Merge Sort
        start = System.nanoTime();

        mergeSort(merge, 0, merge.length - 1);

        end = System.nanoTime();

        double mergeTime = (end - start) / 1_000_000.0;

        // Measure Quick Sort
        start = System.nanoTime();

        quickSort(quick, 0, quick.length - 1);

        end = System.nanoTime();

        double quickTime = (end - start) / 1_000_000.0;

        // Display performance results
        System.out.println("SORTING PERFORMANCE ANALYSIS");

        System.out.println("Input Size: " + size);

        System.out.println("Bubble Sort: " + bubbleTime + " ms");

        System.out.println("Merge Sort: " + mergeTime + " ms");

        System.out.println("Quick Sort: " + quickTime + " ms");

        // Verify sorting correctness
        System.out.println("\nSORTING CORRECTNESS CHECK");

        System.out.println("Bubble Sort Correct: " + isSorted(bubble));

        System.out.println("Merge Sort Correct: " + isSorted(merge));

        System.out.println("Quick Sort Correct: " + isSorted(quick));

        System.out.println("\nAll algorithms completed.");
    }
}
