import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int[] array1 = new int[5];
        int[] array2 = new int[5];

        // Заполнение массивов случайными числами от 0 до 5
        for (int i = 0; i < 5; i++) {
            array1[i] = random.nextInt(6); // от 0 до 5 включительно
            array2[i] = random.nextInt(6);
        }

        // Вывод массивов
        System.out.print("Массив 1: ");
        for (int num : array1) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.print("Массив 2: ");
        for (int num : array2) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Вычисление средних арифметических
        double avg1 = average(array1);
        double avg2 = average(array2);

        System.out.printf("Среднее массива 1: %.2f\n", avg1);
        System.out.printf("Среднее массива 2: %.2f\n", avg2);

        // Сравнение
        if (avg1 > avg2) {
            System.out.println("Среднее арифметическое массива 1 больше.");
        } else if (avg2 > avg1) {
            System.out.println("Среднее арифметическое массива 2 больше.");
        } else {
            System.out.println("Средние арифметические равны.");
        }
    }

    // Метод для вычисления среднего
    public static double average(int[] array) {
        int sum = 0;
        for (int num : array) {
            sum += num;
        }
        return (double) sum / array.length;
    }
}
