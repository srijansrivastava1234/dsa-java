import java.util.Arrays;
import java.util.HashMap;
public class TwoSumBlind {
    static int[] twoSum(int[] nums,int target){
        if(nums == null){
            throw new IllegalArgumentException("Array must not be null"); 
        }
        else if(nums.length<2){
            return new int[]{};
        }
        HashMap <Integer,Integer> seen = new HashMap<>();
        for(int i= 0;i<nums.length;i++){
            int need = target-nums[i];
            if(seen.containsKey(need)){
                return new int[]{seen.get(need),i};
            }
            else{
                seen.put(nums[i],i);
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
    System.out.println("one element array: " + Arrays.toString(twoSum(new int[]{3,3}, 6)));

}
}
