public class BinarySearchReview{
    static int search(int [] nums,int target){

        if(nums == null){
            throw new IllegalArgumentException("ARRAY CANNOT BE NULL");
        }
        else if(nums.length == 0){
            return -1;
        }

        int r = nums.length-1;
        int l = 0;
        int mid = 0;

        while(l<=r){
            mid = l + (r-l)/2;
            if(nums[mid] == target){
                return mid;
            }
            else if(nums[mid]<target){
                l = mid + 1;
            }
            else if(nums[mid] > target){
                r = mid-1;
            }
        }
        return 0;
    }

    public static void main(String[]args){
        System.out.println("empty ->" + search( new int[]{},3));
        System.out.println("single ->" + search( new int[]{7},7));
        System.out.println("last ->" + search( new int[]{1,2,3,4,5},5));
        System.out.println("first ->" + search( new int[]{1,2,4,5,6,7,8},1));
        System.out.println("missing ->" + search( new int[]{1,2,4,5,6,7,8},3));
        try{
        System.out.println("null ->" + search( null,5));
        }
        catch(IllegalArgumentException e){
        System.out.println("null caught ->" + e.getMessage());
        }
    }
}