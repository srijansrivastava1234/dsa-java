public class Slidingwindow {
    public int maxSubarraySum(int[] nums, int k) {
        if(nums==null || k>nums.length ||k<=0){
            throw new IllegalArgumentException("Invalid input");
        }
        int max_subarray_sum = 0;
        int window_sum = 0;
        for (int i = 0;i < k;i++){
            window_sum += nums[i];

        }
        max_subarray_sum = window_sum;
        for (int i = k;i<nums.length;i++){
            window_sum += nums[i]-nums[i-k];
            if(window_sum>max_subarray_sum){
                max_subarray_sum = window_sum;
            }
        }
        return max_subarray_sum;
    }

    public void main(String[]args){
        int[] nums = {2, 1, 5, 1, 3, 2};
        int k = 3;
        System.out.println(maxSubarraySum(nums,k));
    }
}
