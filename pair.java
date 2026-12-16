public class pair {
    public boolean hasPairWithSum(int[] nums,int target){
        if(nums == null){
            return false;
        }
        int left = 0;
        int right = nums.length-1;

        while(left<right){
            int sum = nums[left]+nums[right];

            if(sum<target){
                left++;
            }
            else if(sum> target){
                right --;
            }
            else {
                return true;
            }
        }
        return false;
    }

public void main(String[] args) {
        int[] nums={1, 3, 4, 6, 8, 11};
        int target = 10;
        
        System.out.println(hasPairWithSum(nums,target));
    }
}

