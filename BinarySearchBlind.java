public class BinarySearchBlind {
    static int search(int[] nums,int target){
        if(nums== null){
            throw new IllegalArgumentException("Array is blank");
        }
        else if(nums.length == 0){
            return -1;
        }

        int r = nums.length -1;
        int l = 0;
        int mid = 0;

        while(l<=r){
            mid = l+(r-l)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[mid]<target){
                l = mid+1;
            }
            else if(nums[mid]>target){
                r = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        System.out.println("normal -> " + search(new int[]{1,2,3,4,5,6},5));

    }
}
