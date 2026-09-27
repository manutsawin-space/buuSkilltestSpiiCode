import java.util.*;

public class Two {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String input = scanner.nextLine().trim(); // รับค่าสตริง เช่น [1,1,2,2,2,3]

        // แปลงสตริงเป็น Array ของตัวเลข
        input = input.replace("[", "").replace("]", "");
        String[] tokens = input.split(",");
        int[] birds = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            birds[i] = Integer.parseInt(tokens[i].trim());
        }

        // CODE HERE (ใช้ตัวแปร birds นำไปคำนวณต่อ)
        Arrays.sort(birds);
      int currentCount = 1;
      int maxCount = 0;
      int mostFrequentBird = birds[0];
        for (int i = 0; i < birds.length-1; i++) {
            if (birds[i] == birds[i+1]){
                currentCount++;
            }else {
                if(currentCount > maxCount){
                    maxCount = currentCount;
                    mostFrequentBird = birds[i];
                }
                currentCount = 1;
            }
        }

        if (currentCount > maxCount){
            mostFrequentBird = birds[birds.length - 1];
        }
        System.out.println(mostFrequentBird);

        scanner.close();
    }
}
