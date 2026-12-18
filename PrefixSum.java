import java.util.Arrays;

public class PrefixSum {
    static int[] buildPrefix(int[] nums){
        if(nums==null){
            throw new IllegalArgumentException("Array can not be null");
        }
                else if (nums.length == 0) {
            return new int[]{};
        }
        int[] prefix = new int[nums.length];
        prefix[0] = nums[0];
        for (int i = 1; i < nums.length; i++) {
            prefix[i]=prefix[i-1]+nums[i];
        }
        return prefix;
    }
    static int rangeSum(int[] prefix,int l , int r){
        if(prefix == null||prefix.length==0||l<0||r>=prefix.length||l>r){
            throw new IllegalArgumentException ("input datails wrong");
        }
        if(l==0){
                return prefix[r];
        }
        else{
            return prefix[r]-prefix[l-1];
        }
    }

    public static void main(String[]args){
        int [] nums = {-5, 3, -2, 7};


        int[] prefix = buildPrefix(nums);
        System.out.println(Arrays.toString(prefix));
        System.out.println(rangeSum(prefix,3,1));
    }
}
