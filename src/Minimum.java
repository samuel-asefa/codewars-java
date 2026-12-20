import java.util.Set;
import java.util.TreeSet;

public class Minimum {
    public static int minValue(int[] values) {
        Set<Integer> nums = new TreeSet<>();

        for (int i = 0; i < values.length; i++) {
            nums.add(values[i]);
        }

        StringBuilder result = new StringBuilder();

        for (int num : nums) {
            result.append(num);
        }

        return Integer.parseInt(result.toString());
    }
}
