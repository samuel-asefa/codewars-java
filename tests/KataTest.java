import java.util.Arrays;
import java.util.Objects;

public class KataTest {
    public static void main(String[] args) {
        check("abcxyz", TwoToOne.longest("zzcab", "yxza"));
        check("b", TwoToOne.longest("bb", "bb"));
        check("", TwoToOne.longest("", ""));

        check(129, Minimum.minValue(new int[]{9, 1, 2, 9}));
        check(7, Minimum.minValue(new int[]{7, 7}));
        check(123456789, Minimum.minValue(new int[]{9, 8, 7, 6, 5, 4, 3, 2, 1}));

        String[] words = {"stone", "stones", "bread"};
        check(new String[]{"one", "read"}, WhichAreIn.inArray(
                new String[]{"read", "one", "read", "apple"}, words));
        check(new String[0], WhichAreIn.inArray(new String[]{"pear"}, words));
        check(new String[0], WhichAreIn.inArray(new String[]{"one"}, new String[0]));
        System.out.println("All 9 checks passed");
    }

    private static void check(Object expected, Object actual) {
        if (!Objects.deepEquals(expected, actual)) {
            throw new AssertionError("Expected " + display(expected) + " but got " + display(actual));
        }
    }

    private static String display(Object value) {
        return value instanceof String[] array ? Arrays.toString(array) : value.toString();
    }
}
