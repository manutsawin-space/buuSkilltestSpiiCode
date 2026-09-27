import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class SortingLab {

    public static void main(String[] args) throws IOException {
        // ใช้ BufferedReader เพื่อความเร็วในการรับข้อมูลขนาดใหญ่
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // รับจำนวนข้อมูล N
        String line = reader.readLine();
        if (line == null || line.trim().isEmpty()) return;
        int n = Integer.parseInt(line.trim());

        int[] arr = new int[n];
        
        // รับสมาชิก N ตัวในอาเรย์
        st = new StringTokenizer(reader.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        // insertionSort(arr);
        // selectionSort(arr);
        // bubbleSort(arr);
        // shellSort(arr);
        // mergeSort(arr, 0, n - 1);
        class QuickHelper { void sort(int[] a, int low, int high) { while (low < high) { int i = low, j = high, pivot = a[low + (high - low) / 2]; while (i <= j) { while (a[i] < pivot) i++; while (a[j] > pivot) j--; if (i <= j) { int temp = a[i]; a[i] = a[j]; a[j] = temp; i++; j--; } } if (j - low < high - i) { if (low < j) sort(a, low, j); low = i; } else { if (i < high) sort(a, i, high); high = j; } } } } new QuickHelper().sort(arr, 0, n - 1);
        // radixSort(arr);

        // แสดงผลลัพธ์หลังจากการ Sort
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(arr[i]).append(i == n - 1 ? "" : " ");
        }
        System.out.println(sb.toString());
    }
}
