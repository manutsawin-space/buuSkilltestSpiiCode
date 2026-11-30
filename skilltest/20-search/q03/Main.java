import java.util.Scanner;

public class Main {
    public static int hashSearch(int[] arr, int target) {
        // TODO: เขียนโค้ด Search คืนค่า index ที่พบ หรือคืนค่า -1 ถ้าไม่พบ
                java.util.HashMap<Integer, Integer> indexById = new java.util.HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            indexById.putIfAbsent(arr[i], i);
        }
        return indexById.getOrDefault(target, -1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;

        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int target = sc.nextInt();

        int result = hashSearch(arr, target);
        if (result != -1) {
            System.out.println("Found at index " + result);
        } else {
            System.out.println("Not Found");
        }
        sc.close();
    }
}
