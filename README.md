# Sorting Algorithm Performance Analysis

## Project Overview

This project implements and compares three popular sorting algorithms using Java:

- Bubble Sort
- Merge Sort
- Quick Sort

The project measures execution time and verifies whether each algorithm correctly sorts the input data.

## Technologies Used

- Java
- GitHub
- Online Java Compiler

## Algorithms and Time Complexity

| Algorithm | Best Case | Average Case | Worst Case |
|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) |

## Features

- Tests multiple input sizes: 100, 1,000, 5,000, 10,000 and 20,000.
- Uses identical input data for all three algorithms in each run.
- Performs JVM warm-up before benchmarking.
- Runs each input size 10 times and calculates average execution time.
- Measures execution time using `System.nanoTime()`.
- Checks whether each sorting algorithm produces correctly sorted output.
- Displays performance comparison results.

## Sample Output

```text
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
```

Note: Execution times are from one sample run and may vary depending on the system and runtime conditions.

## Key Findings

- Quick Sort showed the lowest average execution time in these benchmark results.
- Bubble Sort generally takes more time as input size increases.
- Merge Sort provides O(n log n) time complexity in all cases.
- All three algorithms passed sorted-order verification.

## How to Run

1. Clone or download this repository.
2. Open `SortingComparison.java`.
3. Compile the Java program.
4. Run the program.

## Author

**P. Hari Sharanya**

B.Tech Computer Science and Engineering Student

## Latest Performance Results

Average execution time over 10 runs after JVM warm-up.

| Input Size | Bubble Sort (ms) | Merge Sort (ms) | Quick Sort (ms) |
|---:|---:|---:|---:|
| 100 | 0.036153 | 0.017012 | 0.010432 |
| 1000 | 0.920784 | 0.0963948 | 0.0827021 |
| 5000 | 63.5168078 | 5.3371237 | 0.3455109 |
| 10000 | 192.6727834 | 8.7457262 | 4.3672786 |
| 20000 | 538.8172385 | 6.4497603 | 1.4276379 |

### Benchmark Details

- JVM warm-up completed before testing.
- Each input size was tested over 10 runs.
- Average execution time was calculated.
- All three sorting algorithms passed sorted-order verification.
- Identical input data was used for all three algorithms within each run.
- Results may vary depending on the system and JVM environment.

## Performance Comparison Graph

![Sorting Algorithm Performance Comparison](sorting_algorithm_performance.png)

The graph compares the average execution times of Bubble Sort, Merge Sort and Quick Sort for different input sizes.

Note: The Y-axis uses a logarithmic scale to make the differences between algorithms easier to see.
