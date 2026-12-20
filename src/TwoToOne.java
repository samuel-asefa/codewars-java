import java.util.Set;
import java.util.TreeSet;

public class TwoToOne {
    public static String longest(String s1, String s2) {
        Set<Character> letters = new TreeSet<>();

        for (int i = 0; i < s1.length(); i++) {
            letters.add(s1.charAt(i));
        }

        for (int j = 0; j < s2.length(); j++) {
            letters.add(s2.charAt(j));
        }

        StringBuilder result = new StringBuilder();

        for (char c : letters) {
            result.append(c);
        }

        return result.toString();
    }
}
