import java.util.Scanner;

public class SmartParkingRevenue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        int[] durations = new int[n];

        for (int i = 0; i < n && sc.hasNextInt(); i++) {
            durations[i] = sc.nextInt();
        }

        int count30 = 0;
        int count50 = 0;
        int count100 = 0;

        for (int i = 0; i < n; i++) {
            int hours = durations[i];
            if (hours <= 2) {
                count30++;
            } else if (hours <= 5) {
                count50++;
            } else {
                count100++;
            }
        }

        long totalRevenue = (long) count30 * 30 + (long) count50 * 50 + (long) count100 * 100;

        System.out.println(count30 + " " + count50 + " " + count100);
        System.out.println(totalRevenue);

        sc.close();
    }
}
