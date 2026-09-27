import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // Fast I/O สำหรับ Java
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        
        while (line != null && line.trim().isEmpty()) {
            line = br.readLine();
        }
        
        if (line == null) return;

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int[] height = new int[n];

        for (int i = 0; i < n; i++) {
            while (!st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            height[i] = Integer.parseInt(st.nextToken());
        }

        // --- Code Here ---
        int left = 0;
        int right = n - 1;
        int maxArea = 0;

        while (left < right) {
            // คำนวณความสูงและความกว้าง
            int currentHeight = Math.min(height[left], height[right]);
            int currentWidth = right - left;
            
            // คำนวณพื้นที่และเปรียบเทียบหาค่าสูงสุด
            int currentArea = currentHeight * currentWidth;
            maxArea = Math.max(maxArea, currentArea);

            // ขยับเสาฝั่งที่เตี้ยกว่าเพื่อหาโอกาสเจอเสาที่สูงขึ้น
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        // แสดงผลลัพธ์
        System.out.println(maxArea);
    }
}
