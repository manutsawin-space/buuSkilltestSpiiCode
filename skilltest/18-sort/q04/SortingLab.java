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
        for (int gap = n / 2; gap > 0; gap /= 2) { for (int i = gap; i < n; i++) { int temp = arr[i]; int j; for (j = i; j >= gap && arr[j - gap] > temp; j -= gap) arr[j] = arr[j - gap]; arr[j] = temp; } }
        // mergeSort(arr, 0, n - 1);
        // quickSort(arr, 0, n - 1);
        // radixSort(arr);

        // แสดงผลลัพธ์หลังจากการ Sort
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(arr[i]).append(i == n - 1 ? "" : " ");
        }
        System.out.println(sb.toString());
    }
}
