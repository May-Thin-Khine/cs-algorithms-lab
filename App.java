package finalSrc;
import java.util.*;

public class App {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String choice = "";
        while(!choice.equalsIgnoreCase("Q")) {
            displayMenu();
            choice = scanner.nextLine();
            switch(choice) {
                case "1":
                    linearSearchOption();
                    break;
                case "2":
                    binarySearchOption();
                    break;
                case "3":
                    oN2SortingOption();
                    break;
                case "4":
                    oNLogNSortingOption();
                    break;
                case "5":
                    sortingPerformanceOption();
                    break;
                case "q":
                case "Q":
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    static void displayMenu() {
        System.out.println("\nMenu of Searching and Sorting Testbed.");
        System.out.println("");
        System.out.println("1)    Linear searching");
        System.out.println("2)    Binary searching");
        System.out.println("3)    O(n^2) type of sorting");
        System.out.println("4)    O(n*log(n)) type of sorting");
        System.out.println("5)    Sorting performance");
        System.out.println("\nq/Q) Quit");
        System.out.print("\nYour choice: ");
    }

    static void linearSearchOption() {
        System.out.print("In the list are values 0, ..., 9; which value would you like to search with linear search? ");
        int valueToFind = scanner.nextInt();
        scanner.nextLine();
        int[] list = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        boolean found = LinearSearch.search(list, valueToFind);
        if(found) {
            System.out.println("\nFound");
        } else {
            System.out.println("\nNot found");
        }
    }

    static void binarySearchOption() {
        System.out.print("In the list are values 0, ..., 9; which value would you like to search with binary search? ");
        int valueToFind = scanner.nextInt();
        scanner.nextLine();
        Integer[] list = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        boolean found = BinarySearch.search(list, 0, list.length - 1, valueToFind);
        if(found) {
            System.out.println("\nFound");
        } else {
            System.out.println("\nNot found");
        }
    }

    static void oN2SortingOption() {
        Integer[] list = randomInts(10);
        System.out.println("\nData set before insertion sort:");
        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i] + " ");
        }
        System.out.println();
        InsertionSort.sort(list);
        System.out.println("\nData set after insertion sort:");
        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i] + " ");
        }
        System.out.println();
    }

    public static Integer[] randomInts(int numInts) {
        Random rand = new Random();
        Integer[] list = new Integer[numInts];
        for (int i = 0; i < list.length; i++) {
            list[i] = rand.nextInt(200) - 100;
        }
        return list;
    }

    public static int[] randomIntsArray(int numInts) {
        Random rand = new Random();
        int[] list = new int[numInts];
        for (int i = 0; i < list.length; i++) {
            list[i] = rand.nextInt(200) - 100;
        }
        return list;
    }

    static void oNLogNSortingOption() {
        Integer[] list = randomInts(10);

        System.out.println("\nData set before quicksort:");
        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i] + " ");
        }
        System.out.println();

        QuickSort.sort(list);

        System.out.println("\nData set after quicksort:");
        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i] + " ");
        }
        System.out.println();
    }

    static void sortingPerformanceOption() {
        int[] numberOfIntsToSort = {1000, 2000, 3000, 4000, 5000, 6000, 7000, 8000, 9000, 10000};
        String[] algorithms = {"BubbleSort", "InsertionSort", "MergeSort", "QuickSort", "SelectionSort"};

        System.out.println("\n" + "=".repeat(130));
        System.out.printf("%-25s", "No. of integers");
        for (int num : numberOfIntsToSort) {
            System.out.printf("%10d", num);
        }
        System.out.println();
        System.out.println("=".repeat(130));

        for (String algorithm : algorithms) {
            System.out.printf("%-25s", algorithm + ", ms");
            for (int i = 0; i < numberOfIntsToSort.length; i++) {
                int[] list = randomIntsArray(numberOfIntsToSort[i]);
                switch (algorithm) {
                    case "BubbleSort":
                        BubbleSort.sort(list);
                        System.out.printf("%10d", BubbleSort.getMeasurement().getTimeTaken());
                        break;
                    case "InsertionSort":
                        InsertionSort.sort(list);
                        System.out.printf("%10d", InsertionSort.getMeasurement().getTimeTaken());
                        break;
                    case "SelectionSort":
                        SelectionSort.sort(list);
                        System.out.printf("%10d", SelectionSort.getMeasurement().getTimeTaken());
                        break;
                    case "MergeSort":
                        MergeSort.sort(list);
                        System.out.printf("%10d", MergeSort.getMeasurement().getTimeTaken());
                        break;
                    case "QuickSort":
                        QuickSort.sort(list);
                        System.out.printf("%10d", QuickSort.getMeasurement().getTimeTaken());
                        break;
                }
            }
            System.out.println();

            System.out.printf("%-25s", algorithm + ", comparisons");
            for (int i = 0; i < numberOfIntsToSort.length; i++) {
                int[] list = randomIntsArray(numberOfIntsToSort[i]);
                switch (algorithm) {
                    case "BubbleSort":
                        BubbleSort.sort(list);
                        System.out.printf("%10d", BubbleSort.getMeasurement().getNumComparisons());
                        break;
                    case "InsertionSort":
                        InsertionSort.sort(list);
                        System.out.printf("%10d", InsertionSort.getMeasurement().getNumComparisons());
                        break;
                    case "SelectionSort":
                        SelectionSort.sort(list);
                        System.out.printf("%10d", SelectionSort.getMeasurement().getNumComparisons());
                        break;
                    case "MergeSort":
                        MergeSort.sort(list);
                        System.out.printf("%10d", MergeSort.getMeasurement().getNumComparisons());
                        break;
                    case "QuickSort":
                        QuickSort.sort(list);
                        System.out.printf("%10d", QuickSort.getMeasurement().getNumComparisons());
                        break;
                }
            }
            System.out.println();
            System.out.println("-".repeat(130));
        }
    }
}
