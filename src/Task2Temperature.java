import java.util.Scanner;

public class Task2Temperature {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int q = scanner.nextInt();

        // n начальных + максимум q добавлений, места хватит точно
        SortedArray array = new SortedArray(n + q);

        for (int i = 0; i < n; i++) {
            array.add(scanner.nextInt());
        }

        for (int i = 0; i < q; i++) {
            String command = scanner.next();

            if (command.equals("ADD")) {
                array.add(scanner.nextInt());
            } else if (command.equals("CONTAINS")) {
                int x = scanner.nextInt();
                System.out.println(array.contains(x) ? "YES" : "NO");
            } else if (command.equals("REMOVE")) {
                array.remove(scanner.nextInt());
            } else if (command.equals("COUNT_RANGE")) {
                int l = scanner.nextInt();
                int r = scanner.nextInt();
                System.out.println(array.countRange(l, r));
            } else if (command.equals("PRINT")) {
                array.print();
            }
        }
    }
}

// отсортированный массив с операциями из условия
class SortedArray {
    private int[] data;
    private int size;

    SortedArray(int capacity) {
        data = new int[capacity];
        size = 0;
    }

    // вставляем на нужное место, чтобы порядок не ломался
    void add(int x) {
        int pos = lowerBound(x);

        // сдвигаем хвост вправо
        for (int i = size; i > pos; i--) {
            data[i] = data[i - 1];
        }
        data[pos] = x;
        size++;
    }

    boolean contains(int x) {
        int pos = lowerBound(x);
        return pos < size && data[pos] == x;
    }

    // удаляем один экземпляр, если такой есть
    void remove(int x) {
        int pos = lowerBound(x);

        if (pos < size && data[pos] == x) {
            // сдвигаем хвост влево
            for (int i = pos; i < size - 1; i++) {
                data[i] = data[i + 1];
            }
            size--;
        }
    }

    int countRange(int l, int r) {
        return lowerBound(r + 1) - lowerBound(l);
    }

    void print() {
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(data[i]);
        }
        System.out.println();
    }

    // позиция первого элемента, который не меньше x
    private int lowerBound(int x) {
        int left = 0;
        int right = size;

        while (left < right) {
            int mid = (left + right) / 2;
            if (data[mid] < x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }
}
