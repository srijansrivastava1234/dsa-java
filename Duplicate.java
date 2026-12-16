public class Duplicate{
    public boolean containsDuplicate(int[] nums){
        if (nums == null){
            return false;
        }
        for(int i = 0;i<nums.length;i++){
            for(int j = i+1;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    return true;
            }
        }        
    }    
    return false;
    }
    public void main(String[] args) {
        int[] nums = {};

        System.out.println(containsDuplicate(nums));
    }
}