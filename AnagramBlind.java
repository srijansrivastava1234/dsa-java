import java.util.HashMap;
public class AnagramBlind {
    static boolean isAnagram(String s,String t){
        if(s == null|| t== null){
            throw new IllegalArgumentException("String must not be null");
        }
        else if(s.length() != t.length()){
            return false;
        }
        else{
            HashMap<Character,Integer> map = new HashMap<>();
            for(int i = 0 ;i<s.length();i++){
                char c = s.charAt(i);
                map.put(c,map.getOrDefault(c,0)+1);
            }
            for(int i = 0;i<t.length();i++){
                char c = t.charAt(i);
                if(!map.containsKey(c)){
                    return false;
                }
                else{
                    map.put(c,map.getOrDefault(c,0)-1);
                    if(map.get(c)==0){
                        map.remove(c);
                    }
                }
            }
        }
        return true;
    }
    public static void main(String[] args) {
        System.out.println("anagram/nagaram " + isAnagram("anagram","nagaram"));
        System.out.println("car/rat " + isAnagram("rat","car"));
        System.out.println("aab/abb " + isAnagram("aab","abb"));
        System.out.println("dodbaddog/dagbo " + isAnagram("dogbaddog","dagbo"));
        System.out.println("empty -> " + isAnagram("",""));
        try {
            System.out.println("null -> " + isAnagram(null,"abc"));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
