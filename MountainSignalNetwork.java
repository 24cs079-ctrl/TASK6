import java.util.*;

public class MountainSignalNetwork {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextInt()) {
            scanner.close();
            return;
        }

        int n = scanner.nextInt();
        int[] heights = new int[n];

        for (int i = 0; i < n; i++) {
            heights[i] = scanner.nextInt();
        }

        List<Integer> suitableTowers = new ArrayList<>();
        int maxFromRight = heights[n - 1];
        suitableTowers.add(maxFromRight);

        for (int i = n - 2; i >= 0; i--) {
            if (heights[i] > maxFromRight) {
                maxFromRight = heights[i];
                suitableTowers.add(heights[i]);
            }
        }

        Collections.reverse(suitableTowers);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < suitableTowers.size(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(suitableTowers.get(i));
        }

        System.out.println(sb.toString());
        System.out.println(suitableTowers.size());

        scanner.close();
    }
}
