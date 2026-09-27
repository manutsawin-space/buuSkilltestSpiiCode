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
        // quickSort(arr, 0, n - 1);
        if (n > 0) { int max = arr[0]; for (int value : arr) if (value > max) max = value; int[] output = new int[n]; for (int exp = 1; max / exp > 0; exp *= 10) { int[] count = new int[10]; for (int value : arr) count[(value / exp) % 10]++; for (int i = 1; i < 10; i++) count[i] += count[i - 1]; for (int i = n - 1; i >= 0; i--) output[--count[(arr[i] / exp) % 10]] = arr[i]; System.arraycopy(output, 0, arr, 0, n); if (exp > Integer.MAX_VALUE / 10) break; } }

        // แสดงผลลัพธ์หลังจากการ Sort
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(arr[i]).append(i == n - 1 ? "" : " ");
        }
        System.out.println(sb.toString());
    }
}
