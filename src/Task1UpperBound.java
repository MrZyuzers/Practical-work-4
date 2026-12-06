import java.util.Scanner;

public class Task1UpperBound {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int q = scanner.nextInt();

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        // отвечаем на каждый запрос
        for (int i = 0; i < q; i++) {
            int x = scanner.nextInt();
            System.out.println(lastNotGreater(array, x));
        }
    }

    // последний элемент, который не больше x, или -1 если такого нет
    static int lastNotGreater(int[] array, int x) {
        int left = 0;
        int right = array.length; // right стоит ЗА последним элементом

        while (left < right) {
            int mid = (left + right) / 2;
            if (array[mid] <= x) {
                left = mid + 1; // mid подходит, идем правее
            } else {
                right = mid; // mid уже больше x, идем левее
            }
        }

        // после цикла left - позиция первого элемента больше x
        if (left == 0) {
            return -1;
        }
        return array[left - 1];
    }
}
