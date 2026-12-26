import java.util.*;
public class TwoSumReview {
    static int[] twoSum(int[]nums,int target){
        if(nums == null){
            throw new IllegalArgumentException("ARRAY IS EMPTY");
        }
        else if(nums.length== 0){
            return new int[]{};
        }

        HashMap<Integer,Integer> seen = new HashMap<>();
        for(int i = 0; i<nums.length; i++){
            int need = target-nums[i];
            if(seen.containsKey(need)){
                return new int[]{seen.get(need),i};
            }
            else{
                seen.put(nums[i], i);
            }
        }
        return new int []{};
    }   
    
    
    public static void main(String[] args) {
        System.out.println("EMPTY" + Arrays.toString(twoSum(new int[]{}, 8)));
        System.out.println("NORMAL" + Arrays.toString(twoSum(new int[]{1,2,3}, 10)));
        System.out.println("SIMPLE" + Arrays.toString(twoSum(new int[]{-3,4,3,90}, 0)));
        System.out.println("SIX" + Arrays.toString(twoSum(new int[]{2,7,11,15}, 9)));
        try {
            System.out.println(Arrays.toString(twoSum(null, 8)));
        } catch (IllegalArgumentException e) {
            System.out.println("invalid -> caught: " + e.getMessage());
        }    
    }
}
