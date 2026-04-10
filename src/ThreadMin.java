public class ThreadMin extends Thread {
    private final int startIndex;
    private final int finishIndex;
    private final ArrClass arrClass;

    public ThreadMin(int startIndex, int finishIndex, ArrClass arrClass) {
        this.startIndex = startIndex;
        this.finishIndex = finishIndex;
        this.arrClass = arrClass;
    }

    @Override
    public void run() {
        ArrClass.MinResult result = arrClass.partMin(startIndex, finishIndex);
        arrClass.collectMin(result.minValue, result.minIndex);
        arrClass.incThreadCount();
    }
}