public class SearchInsert {
    static int SearchInsert(int[] nums,int target){
        if(nums == null){
            throw new IllegalArgumentException("Array can not be null");
        }
        else if (nums.length == 0)
            return 0;
        int l = 0;
        int r = nums.length-1;
        int mid = 0;

        while(l<=r){
            mid = l+(r-l)/2;
            if(nums[mid]==target){
                return mid;
            }
            else if(nums[mid]<target){
                r = mid+1; 
            }
            else if(nums[mid]>target){
                r = mid-1;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        System.out.println("empty -> " + SearchInsert(new int[]{1, 3, 5, 6}, 7));

        }
    }

