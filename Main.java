import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ThreadLocalRandom;

public class Main {

    private static final int ARRAY_SIZE = 1_000_000;

    public static void main(String[] args) {
        int[] array = new int[ARRAY_SIZE];

        for (int i = 0; i < array.length; i++) {
            array[i] = ThreadLocalRandom.current().nextInt(0, 101);
        }

        // Підрахунок через ForkJoin
        long fjStartTime = System.nanoTime();
        CountSum task = new CountSum(array, 0, array.length);
        long fjResult = ForkJoinPool.commonPool().invoke(task);
        long fjEndTime = System.nanoTime();

        // Перевірочний підрахунок звичайним циклом
        long loopStartTime = System.nanoTime();
        long loopResult = 0;
        for (int value : array) {
            loopResult += value;
        }
        long loopEndTime = System.nanoTime();

        System.out.println("ForkJoin Result:");
        System.out.println("Sum: " + fjResult);
        System.out.printf("Counted in %.2f ms%n%n", (fjEndTime - fjStartTime) / 1_000_000.0);

        System.out.println("Loop Verification Result:");
        System.out.println("Sum: " + loopResult);
        System.out.printf("Counted in %.2f ms%n%n", (loopEndTime - loopStartTime) / 1_000_000.0);

        System.out.println("Sums match: " + (fjResult == loopResult));
    }
}