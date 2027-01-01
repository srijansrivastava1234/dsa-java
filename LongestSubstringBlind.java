import java.util.HashSet;
public class LongestSubstringBlind {
    static int lengthOfLongestSubstring(String s){
        if(s == null){
            throw new IllegalArgumentException("STRING IS EMPTY");
        }
        else if(s.length() == 0){
            return 0;
        }

        HashSet<Character>seen = new HashSet<>();
        int l = 0;
        int maxLen = 0;

        for(int r = 0; r<s.length();r++){
            char c = s.charAt(r);
            while(seen.contains(c)){
                seen.remove(s.charAt(l));
                l++;
            }
            seen.add(c);

            maxLen = Math.max(maxLen,r-l+1);
        }
        return maxLen;
    }
    public static void main(String[] args) {
    System.out.println("empty -> " + lengthOfLongestSubstring(""));
    System.out.println("all-same -> " + lengthOfLongestSubstring("bbbbb"));
    System.out.println("basic -> " + lengthOfLongestSubstring("abcabcbb"));
    System.out.println("mid-dup -> " + lengthOfLongestSubstring("pwwkew"));
    System.out.println("dvdf -> " + lengthOfLongestSubstring("dvdf"));
    try {
        System.out.println("null -> " + lengthOfLongestSubstring(null));
    } catch (IllegalArgumentException e) {
        System.out.println("null -> caught: " + e.getMessage());
    }
    }
}

