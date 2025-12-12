package finalSrc;
public class BubbleSort {
    private static Measurement measurement = new Measurement();

    public static void sort(int[] data) {
        long startTime = System.nanoTime();
        long comparisons = 0;

        for (int i = 0; i < data.length - 1; i++) {
            for (int j = 0; j < data.length - i - 1; j++) {
                comparisons++;
                if (data[j] > data[j + 1]) {
                    int temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }

        long endTime = System.nanoTime();
        measurement.setTimeTaken((endTime - startTime) / 1000000);
        measurement.setNumComparisons(comparisons);
    }

    public static Measurement getMeasurement() {
        return measurement;
    }
}
