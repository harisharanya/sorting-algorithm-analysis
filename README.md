Sorting Algorithm Performance Analysis

Project Overview

This project implements and compares three popular sorting algorithms using Java:

- Bubble Sort
- Merge Sort
- Quick Sort

The project measures execution time and verifies whether each algorithm correctly sorts the input data.

Technologies Used

- Java
- GitHub
- Online Java Compiler

Algorithms and Time Complexity

Algorithm| Best Case| Average Case| Worst Case
Bubble Sort| O(n)| O(n²)| O(n²)
Merge Sort| O(n log n)| O(n log n)| O(n log n)
Quick Sort| O(n log n)| O(n log n)| O(n²)

Features

- Generates 5,000 random numbers.
- Uses identical input data for all algorithms.
- Measures execution time using "System.nanoTime()".
- Checks whether each sorting algorithm produces correctly sorted output.
- Displays performance comparison results.

Sample Output

SORTING PERFORMANCE ANALYSIS
Input Size: 5000

Bubble Sort: 48.168058 ms
Merge Sort: 1.405358 ms
Quick Sort: 1.03371 ms

SORTING CORRECTNESS CHECK
Bubble Sort Correct: true
Merge Sort Correct: true
Quick Sort Correct: true

All algorithms completed.

Note: Execution times are from one sample run and may vary depending on the system and runtime conditions.

Key Findings

- Bubble Sort generally takes more time for large inputs.
- Merge Sort provides O(n log n) time complexity in all cases.
- Quick Sort performed fastest in the sample run.
- All three algorithms passed the sorted-order verification check.

How to Run

1. Clone or download this repository.
2. Open "SortingComparison.java".
3. Compile the Java program.
4. Run the program.

Author

P. Hari Sharanya

B.Tech Computer Science and Engineering Student
