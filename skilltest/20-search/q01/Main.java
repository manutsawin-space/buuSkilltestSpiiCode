import java.util.Scanner;

public class Main {
    public static int sequentialSearch(int[] arr, int target) {
        // TODO: เขียนโค้ด Sequential Search คืนค่า index ที่พบ หรือคืนค่า -1 ถ้าไม่พบ
                for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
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

        int result = sequentialSearch(arr, target);
        if (result != -1) {
            System.out.println("Found at index " + result);
        } else {
            System.out.println("Not Found");
        }
        sc.close();
    }
}
