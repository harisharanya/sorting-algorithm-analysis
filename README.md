# sorting-algorithm-analysis
Java Sorting Algorithm Performance Analysis
public class SortingComparison {

    public static void main(String[] args) {

        int[] numbers = {45, 12, 89, 23, 5};

        System.out.println("Before Sorting:");

        for (int n : numbers) {
            System.out.print(n + " ");
        }

        // Bubble Sort
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = 0; j < numbers.length - i - 1; j++) {

                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }

        System.out.println("\nAfter Sorting:");

        for (int n : numbers) {
            System.out.print(n + " ");
        }
    }
}
