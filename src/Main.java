import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt(); // عدد حالات الاختبار

        for (int testCase = 0; testCase < t; testCase++) {
            int n = scanner.nextInt();
            int[] arr = new int[n];

            // قراءة المصفوفة
            for (int i = 0; i < n; i++) {
                arr[i] = scanner.nextInt();
            }

            // خريطة لتخزين عدد مرات ظهور كل رقم
            Map<Integer, Integer> count = new HashMap<>();
            int answer = -1;

            for (int num : arr) {
                // زيادة العداد للرقم الحالي
                count.put(num, count.getOrDefault(num, 0) + 1);

                // إذا ظهر الرقم 3 مرات أو أكثر
                if (count.get(num) >= 3 && answer == -1) {
                    answer = num;
                }
            }

            System.out.println(answer);
        }

        scanner.close();
    }
}