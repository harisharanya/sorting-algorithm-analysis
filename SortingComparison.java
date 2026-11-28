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

    int[] sizes = {100, 1000, 5000, 10000, 20000};
    int repetitions = 10;

    Random random = new Random(42);

    System.out.println("SORTING PERFORMANCE ANALYSIS");
    System.out.println("Warm-up completed before testing");
    System.out.println("Average time over " + repetitions + " runs");
    System.out.println("------------------------------------------");

    // JVM warm-up
    int[] warmup = new int[1000];

    for (int i = 0; i < warmup.length; i++) {
        warmup[i] = random.nextInt(100000);
    }

    int[] warmBubble = warmup.clone();
    int[] warmMerge = warmup.clone();
    int[] warmQuick = warmup.clone();

    bubbleSort(warmBubble);
    mergeSort(warmMerge, 0, warmMerge.length - 1);
    quickSort(warmQuick, 0, warmQuick.length - 1);

    System.out.println("JVM Warm-up: Completed");

    // Test different input sizes
    for (int size : sizes) {

        long bubbleTotal = 0;
        long mergeTotal = 0;
        long quickTotal = 0;

        boolean allCorrect = true;

        for (int run = 0; run < repetitions; run++) {

            int[] original = new int[size];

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
            bubbleTotal += System.nanoTime() - start;

            // Measure Merge Sort
            start = System.nanoTime();
            mergeSort(merge, 0, merge.length - 1);
            mergeTotal += System.nanoTime() - start;

            // Measure Quick Sort
            start = System.nanoTime();
            quickSort(quick, 0, quick.length - 1);
            quickTotal += System.nanoTime() - start;

            // Verify correctness
            if (!isSorted(bubble) ||
                !isSorted(merge) ||
                !isSorted(quick)) {
                allCorrect = false;
            }
        }

        // Calculate average time
        double bubbleAverage =
            bubbleTotal / (double) repetitions / 1_000_000.0;

        double mergeAverage =
            mergeTotal / (double) repetitions / 1_000_000.0;

        double quickAverage =
            quickTotal / (double) repetitions / 1_000_000.0;

        // Display results
        System.out.println("\nInput Size: " + size);

        System.out.println("Bubble Sort Average: "
                + bubbleAverage + " ms");

        System.out.println("Merge Sort Average: "
                + mergeAverage + " ms");

        System.out.println("Quick Sort Average: "
                + quickAverage + " ms");

        System.out.println("All Sorting Correct: " + allCorrect);
    }

    System.out.println("\nPerformance Analysis Completed!");
    }
}
