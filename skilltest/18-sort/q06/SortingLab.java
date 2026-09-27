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
        class MergeHelper { void sort(int[] a, int left, int right) { if (left >= right) return; int mid = left + (right - left) / 2; sort(a, left, mid); sort(a, mid + 1, right); merge(a, left, mid, right); } void merge(int[] a, int left, int mid, int right) { int[] temp = new int[right - left + 1]; int i = left, j = mid + 1, k = 0; while (i <= mid && j <= right) temp[k++] = a[i] <= a[j] ? a[i++] : a[j++]; while (i <= mid) temp[k++] = a[i++]; while (j <= right) temp[k++] = a[j++]; for (int x = 0; x < temp.length; x++) a[left + x] = temp[x]; } } new MergeHelper().sort(arr, 0, n - 1);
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
