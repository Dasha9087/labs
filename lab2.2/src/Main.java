import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Ввод размерности
        System.out.print("Введите размерность матрицы n: ");
        int n = scanner.nextInt();

        int[][] a = new int[n][n];

        // Заполнение матрицы случайными числами от -n до n
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = random.nextInt(2 * n + 1) - n; // диапазон [-n; n]
            }
        }

        // Вывод исходной матрицы
        System.out.println("Исходная матрица:");
        printMatrix(a);

        // Преобразование строк: нули в конец
        for (int i = 0; i < n; i++) {
            a[i] = moveZerosToEnd(a[i]);
        }

        // Вывод преобразованной матрицы
        System.out.println("Матрица после преобразования:");
        printMatrix(a);
    }

    // Метод для вывода матрицы
    public static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.printf("%3d ", val);
            }
            System.out.println();
        }
    }

    // Метод для переноса нулей в конец строки
    public static int[] moveZerosToEnd(int[] row) {
        int[] result = new int[row.length];
        int index = 0;

        // Сначала добавляем все ненулевые элементы
        for (int val : row) {
            if (val != 0) {
                result[index++] = val;
            }
        }

        // Остальные места автоматически остаются нулями
        return result;
    }
}
