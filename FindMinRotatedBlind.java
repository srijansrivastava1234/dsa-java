public class FindMinRotatedBlind {
    static int findMin(int[] nums){
        if(nums == null){
            throw new IllegalArgumentException("array is null");
        }
        else if(nums.length == 0){
            throw new IllegalArgumentException("Array is Empty");
        }

        int l = 0;
        int r = nums.length-1;

        while(l<r){
            int mid = l+(r-l)/2;
            if(nums[mid]>nums[r]){
                l = mid+1;
            }
            else{
                r = mid;
            }
        }
        return nums[l];
    }
    public static void main(String[] args) {
        System.out.println(findMin(new int[]{4, 5, 6, 7, 0, 1, 2, 3}));
        System.out.println(findMin(new int[]{0, 1, 2, 3, 4, 5, 6, 7, -3, -2, -1}));
        System.out.println(findMin(new int[]{3, 4, 5, 6, 7, 8}));
        System.out.println(findMin(new int[]{5}));
        try {
        System.out.println("null -> " + findMin(null));
            } catch (IllegalArgumentException e) {
        System.out.println("null -> caught: " + e.getMessage());
            }
        try {
        System.out.println(findMin(new int[]{}));
            } catch (IllegalArgumentException f) {
        System.out.println("null -> caught: " + f.getMessage());
        }
    
}
}
