public class practice{
    static int findMax(int[] nums){

        if(nums == null || nums.length == 0){
            throw new IllegalArgumentException("Array must not be null or empty");
        }
        int max = nums[0];
        for(int i = 1;i<nums.length;i++){
            if (nums[i]>max){
                max = nums[i];
            }
        }
        return max;
    }
    public static void main(String[]args){int[] nums = null;
    System.out.println(findMax(nums));
}}