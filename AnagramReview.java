
import java.util.HashMap;

public class AnagramReview {

    static boolean isAnagram(String s, String t) {
        if (s == null || t == null) {
            throw new IllegalArgumentException("Strings must not be null");
        }
        if (s.length() != t.length()) {
            return false;
        }
        HashMap<Character, Integer> freq = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            int count = freq.getOrDefault(c, 0);
            if (count == 0) {
                return false;
            }
            freq.put(c, count - 1);
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("empty -> " + isAnagram("", ""));
        System.out.println("anagram -> " + isAnagram("anagram", "nagaram"));
        System.out.println("diff -> " + isAnagram("rat", "car"));
        System.out.println("len -> " + isAnagram("ab", "a"));
        try {
            System.out.println("null -> " + isAnagram(null, "abc"));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
