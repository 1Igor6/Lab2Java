import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть кількість елементів масиву: ");
        int dim = scanner.nextInt();

        System.out.print("Введіть кількість потоків: ");
        int threadNum = scanner.nextInt();

        ArrClass arrClass = new ArrClass(dim, threadNum);

        if (dim <= 50) {
            System.out.println("Масив:");
            arrClass.printArray();
        }

        System.out.println("\nПошук мінімального елемента у " + threadNum + " потоках...");
        ArrClass.MinResult result = arrClass.threadMin();

        System.out.println("Мінімальний елемент: " + result.minValue);
        System.out.println("Індекс мінімального елемента: " + result.minIndex);
    }
}