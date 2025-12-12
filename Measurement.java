package finalSrc;
public class Measurement {
    private long timeTaken;
    private long numComparisons;

    public Measurement() {
        this.timeTaken = 0;
        this.numComparisons = 0;
    }

    public void setTimeTaken(long timeTaken) {
        this.timeTaken = timeTaken;
    }

    public void setNumComparisons(long numComparisons) {
        this.numComparisons = numComparisons;
    }

    public long getTimeTaken() {
        return timeTaken;
    }

    public long getNumComparisons() {
        return numComparisons;
    }
}
