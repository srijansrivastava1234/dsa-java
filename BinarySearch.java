public class BinarySearch {
    static int search(int [] nums,int target){
        if(nums == null){
            throw new IllegalArgumentException("no elements to search");
        }
        else if(nums.length == 0){
            return -1;
        }

        int r = nums.length-1;
        int l = 0;
        int mid = 0;

        while(l<=r){
        mid = l+(r-l)/2;
        if(nums[mid]==target){
            return mid;
        }
        else if(nums[mid]<target){
            l = mid+1;
        }

        else if(nums[mid]>target){
            r=mid-1;
        }
        }

        return -1;
    }
    

    public static void main(String[] args) {
        System.out.println("empty -> " + search(new int[]{}, 7));
        System.out.println("missing -> " + search(new int[]{1,2,3,4,5,6,8,9,10},7));
        System.out.println("normal -> " + search(new int[]{1,2,3,4,5,6,7,8,9,10},7));
        System.out.println("single ->" + search(new int[]{7},7));
        try {
            System.out.println("null -> " + search(null,7));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }


}
