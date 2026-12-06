import java.util.Scanner;

public class Task3SelectionSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        int comparisons = 0;
        int swaps = 0;

        // сортировка выбором
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            // ищем минимум в неотсортированной части
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }

            // ставим минимум на место i
            if (minIndex != i) {
                int temp = array[i];
                array[i] = array[minIndex];
                array[minIndex] = temp;
                swaps++;
            }
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(array[i]);
        }
        System.out.println();
        System.out.println("сравнений: " + comparisons);
        System.out.println("обменов: " + swaps);
    }
}
