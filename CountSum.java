import java.util.concurrent.RecursiveTask;

public class CountSum extends RecursiveTask<Long> {

    private static final int MINIMUM = 20;

    private final int[] array;
    private final int first;
    private final int last;

    public CountSum(int[] array, int first, int last) {
        this.array = array;
        this.first = first;
        this.last = last;
    }

    @Override
    protected Long compute() {
        if (last - first < MINIMUM) {
            long sum = 0;
            for (int i = first; i < last; i++) {
                sum += array[i];
            }
            return sum;
        }

        int middle = first + ((last - first) >>> 1);

        CountSum left = new CountSum(array, first, middle);
        CountSum right = new CountSum(array, middle, last);

        left.fork();
        long rightResult = right.compute();
        long leftResult = left.join();

        return leftResult + rightResult;
    }
}