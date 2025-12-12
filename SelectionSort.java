package finalSrc;
public class SelectionSort {
    private static Measurement measurement = new Measurement();

    /**
     * Sorts the specified array of integers using the selection
     * sort algorithm.
     *
     * @param data the array to be sorted
     */
    public static <T extends Comparable<T>>
        void selectionSort(T[] data)
    {
        int min;
        T temp;

        for (int index = 0; index < data.length-1; index++)
        {
            min = index;
            for (int scan = index+1; scan < data.length; scan++)
                if (data[scan].compareTo(data[min])<0)
                    min = scan;

            swap(data, min, index);
        }
    }

	/**
	 * Swaps to elements in an array. Used by various sorting algorithms.
	 *
	 * @param data   the array in which the elements are swapped
	 * @param index1 the index of the first element to be swapped
	 * @param index2 the index of the second element to be swapped
	 */
	private static <T extends Comparable<T>>
        void swap(T[] data, int index1, int index2)
	{
        T temp = data[index1];
        data[index1] = data[index2];
        data[index2] = temp;
	}

    public static void sort(int[] data) {
        long startTime = System.nanoTime();
        long comparisons = 0;

        for (int i = 0; i < data.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < data.length; j++) {
                comparisons++;
                if (data[j] < data[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = data[minIndex];
            data[minIndex] = data[i];
            data[i] = temp;
        }

        long endTime = System.nanoTime();
        measurement.setTimeTaken((endTime - startTime) / 1000000);
        measurement.setNumComparisons(comparisons);
    }

    public static Measurement getMeasurement() {
        return measurement;
    }
}
