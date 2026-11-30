
import java.util.HashSet;

public class Pairsum {
    public static void main(String[] args) {
        int[] numbers = {2, 4, 3, 5, 7, 8, 9};
        int target = 7;

        HashSet<Integer> seen = new HashSet<>();

        System.out.println("Pairs with sum " + target + ":");
        for (int num : numbers) {
            int complement = target - num;

            if (seen.contains(complement)) {
                System.out.println("(" + complement + ", " + num + ")");
            }
            seen.add(num);
        }
    }
}