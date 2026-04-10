import java.util.Random;

public class ArrClass {
    private final int dim;
    private final int threadNum;
    public final int[] arr;

    public static class MinResult {
        public final int minValue;
        public final int minIndex;

        public MinResult(int minValue, int minIndex) {
            this.minValue = minValue;
            this.minIndex = minIndex;
        }
    }

    public ArrClass(int dim, int threadNum) {
        this.dim = dim;
        this.threadNum = threadNum;
        arr = new int[dim];

        Random random = new Random();

        for (int i = 0; i < dim; i++) {
            arr[i] = random.nextInt(100) + 1;
        }

        int negativeIndex = random.nextInt(dim);
        arr[negativeIndex] = -99;
    }

    public void printArray() {
        for (int i = 0; i < dim; i++) {
            System.out.println("arr[" + i + "] = " + arr[i]);
        }
    }

    public MinResult partMin(int startIndex, int finishIndex) {
        int min = arr[startIndex];
        int minIndex = startIndex;

        for (int i = startIndex + 1; i < finishIndex; i++) {
            if (arr[i] < min) {
                min = arr[i];
                minIndex = i;
            }
        }

        return new MinResult(min, minIndex);
    }

    private int globalMin = Integer.MAX_VALUE;
    private int globalMinIndex = -1;
    private int threadCount = 0;

    public synchronized MinResult getMin() {
        while (threadCount < threadNum) {
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return new MinResult(globalMin, globalMinIndex);
    }

    public synchronized void collectMin(int localMin, int localMinIndex) {
        if (localMin < globalMin) {
            globalMin = localMin;
            globalMinIndex = localMinIndex;
        }
    }

    public synchronized void incThreadCount() {
        threadCount++;
        notify();
    }

    public MinResult threadMin() {
        globalMin = Integer.MAX_VALUE;
        globalMinIndex = -1;
        threadCount = 0;

        ThreadMin[] threadMins = new ThreadMin[threadNum];

        for (int i = 0; i < threadNum; i++) {
            int startIndex = i * dim / threadNum;
            int finishIndex = (i + 1) * dim / threadNum;

            threadMins[i] = new ThreadMin(startIndex, finishIndex, this);
            threadMins[i].start();
        }

        return getMin();
    }
}