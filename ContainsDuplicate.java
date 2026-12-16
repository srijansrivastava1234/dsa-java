import java.util.HashSet;
public class ContainsDuplicate {
    static boolean containsDuplicate(int[] nums){
        if(nums == null){
            throw new IllegalArgumentException("Array must not be empty or null");
        }

            HashSet<Integer> seen = new HashSet<>();
            for(int i = 0;i<nums.length;i++){
                if (seen.contains(nums[i])){
                    return true;
                }else{
                    seen.add(nums[i]);
                }
            }
            return false;
    }

    public void main(String[]args){
        int [] nums = null;
        System.out.println(containsDuplicate(nums));
    }
}
