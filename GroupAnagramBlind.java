import java.util.*;
public class GroupAnagramBlind{
    static List<List<String>> groupAnagram(String[] strs){
        if(strs==null){
            throw new IllegalArgumentException("string can not be null");
        }
        HashMap<String,List<String>> map = new HashMap<>();
        for(String s:strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            if(!map.containsKey(key)){
                map.put(key,new ArrayList<>());
            }
            map.get(key).add(s);
        }
        return new ArrayList<>(map.values());
    }

    public static void main(String[] args){
        String[] strs = null;
        System.out.println(groupAnagram(strs));
        
 
    }
}