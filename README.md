# Searching and Sorting Testbed

A simple Java console application demonstrating linear/binary search and multiple sorting algorithms (Bubble, Insertion, Selection, Merge, Quick), with timing and comparison metrics.

## Project Structure

- finalSrc/App.java — main menu and orchestrator
- finalSrc/Measurement.java — captures `timeTaken` and `numComparisons`
- finalSrc/LinearSearch.java — linear search (int[])
- finalSrc/BinarySearch.java — binary search (generic T[])
- finalSrc/BubbleSort.java — bubble sort + metrics
- finalSrc/InsertionSort.java — insertion sort (generic + int[]/Integer[] overloads) + metrics
- finalSrc/SelectionSort.java — selection sort + metrics
- finalSrc/MergeSort.java — merge sort (generic + int[]) + metrics
- finalSrc/QuickSort.java — quick sort (generic + int[]) + metrics
- performance_data.csv — Excel-ready performance dataset
- performance_diagram.md — tables and analysis for report
- finalSrc/UML.mermaid — Mermaid class diagram (architecture overview)

## Requirements

- JDK 8+ installed and available on PATH
- Windows PowerShell (or any terminal)

## Build and Run

```powershell
cd D:\pl3\final ##or whatever repo you save this project file
javac finalSrc/App.java
java finalSrc.App
```

## Menu Options

- 1: Linear searching (int array)
- 2: Binary searching (Integer array)
- 3: O(n^2) type of sorting — insertion sort demo (before/after)
- 4: O(n·log n) type of sorting — quick sort demo (before/after)
- 5: Sorting performance — prints timings and comparison counts for multiple sizes
- q/Q: Quit

## Performance Data

- Raw results exported to: `performance_data.csv`
- Ready-to-paste tables and commentary: `performance_diagram.md`

## Architecture Diagram (UML)

- Mermaid class diagram: `finalSrc/UML.mermaid`
- Preview online (e.g., Mermaid Live Editor) or within VS Code using a Mermaid extension.

## Testing Notes

- Tested via the interactive menu and scripted runs
- For reproducibility, avoid other heavy apps while measuring
- QuickSort and MergeSort consistently outperform O(n^2) sorts on larger inputs

## Instructor Setup

1. Open IntelliJ (or any Java IDE)
2. Create a new Java project, set JDK 8+
3. Mark `finalSrc` as a source root or copy contents into `src`
4. Ensure package declarations remain as `finalSrc`
5. Run `App.main()` to use the menu
6. Use option 5 for performance outputs; export to CSV if needed

## License

Educational use only; no external dependencies.
