import java.util.*;

public class Main {

    public static void main(String[] args) {
        task1();
        // task2();
        // task3();
        // task4();
        // task5();
        // task6();
    }

    // 1-тапсырма
    static void task1() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int d = sc.nextInt();
            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < d; j++) {
                row.add(sc.nextInt());
            }

            lines.add(row);
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            int y = sc.nextInt();

            if (x >= 1 && x <= lines.size() && y >= 1 && y <= lines.get(x - 1).size()) {
                System.out.println(lines.get(x - 1).get(y - 1));
            } else {
                System.out.println("ERROR!");
            }
        }
    }

    // 2-task
    static void task2() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        int q = sc.nextInt();

        for (int i = 0; i < q; i++) {
            String command = sc.next();

            if (command.equals("Insert")) {
                int x = sc.nextInt();
                int y = sc.nextInt();
                list.add(x, y);
            } else if (command.equals("Delete")) {
                int x = sc.nextInt();
                list.remove(x);
            }
        }

        for (int i = 0; i < list.size(); i++) {
            System.out.print(list.get(i));
            if (i != list.size() - 1) {
                System.out.print(" ");
            }
        }
    }

    // 3-task
    static void task3() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        Deque<Integer> shelf = new ArrayDeque<>();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int type = sc.nextInt();

            if (type == 1) {
                int disk = sc.nextInt();
                shelf.addFirst(disk);
            } else if (type == 2) {
                int disk = sc.nextInt();
                shelf.addLast(disk);
            } else if (type == 3) {
                result.append(shelf.removeFirst()).append(" ");
            } else if (type == 4) {
                result.append(shelf.removeLast()).append(" ");
            }
        }

        System.out.println(result.toString().trim());
    }

    // 4-task
    static void task4() {
        Scanner sc = new Scanner(System.in);
        Stack<Integer> stack = new Stack<>();

        while (sc.hasNextInt()) {
            stack.push(sc.nextInt());
        }

        reverseStack(stack);

        while (!stack.isEmpty()) {
            System.out.print(stack.pop());
            if (!stack.isEmpty()) {
                System.out.print(" ");
            }
        }
    }

    static void insertAtBottom(Stack<Integer> stack, int item) {
        if (stack.isEmpty()) {
            stack.push(item);
            return;
        }

        int top = stack.pop();
        insertAtBottom(stack, item);
        stack.push(top);
    }

    static void reverseStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int top = stack.pop();
        reverseStack(stack);
        insertAtBottom(stack, top);
    }

    // 5-task
    static void task5() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] students = new int[n];
        for (int i = 0; i < n; i++) {
            students[i] = sc.nextInt();
        }

        int[] samsas = new int[n];
        for (int i = 0; i < n; i++) {
            samsas[i] = sc.nextInt();
        }

        System.out.println(countStudents(students, samsas));
    }

    static int countStudents(int[] students, int[] samsas) {
        int[] count = new int[2];

        for (int s : students) {
            count[s]++;
        }

        for (int s : samsas) {
            if (count[s] == 0) {
                break;
            }
            count[s]--;
        }

        return count[0] + count[1];
    }

    // 6-task
    static void task6() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        buildMaxHeap(arr);

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i != n - 1) {
                System.out.print(" ");
            }
        }
    }

    static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }

        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void buildMaxHeap(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }
    }
}