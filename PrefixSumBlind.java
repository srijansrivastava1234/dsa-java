import java.util.Arrays;

public class PrefixSumBlind {
    static int[] BuildPrefix(int[] nums){
        if(nums == null){
            throw new IllegalArgumentException("Array can not be negative");
        }
        else if(nums.length == 0){
            return new int[]{};
        }
        int[] prefix = new int[nums.length];

        prefix[0]=nums[0];

        for(int i = 1; i<nums.length;i++){
            prefix[i] = prefix[i-1]+nums[i];
        }
        return prefix;
    }    

    static int rangeSum(int[]prefix, int l,int r){
        if(prefix == null || prefix.length ==0 || l<0||r>=prefix.length||l>r){
            throw new IllegalArgumentException("invalid Input");
        }
        else if(l==0){
            return prefix[r];
        }
        else{
            return prefix[r]-prefix[l-1];
        }   
    }


    public static void main(String[] args) {
    int[] p1 = BuildPrefix(new int[]{200, 400, 100, 500, 300});
    System.out.println("prefix1 -> " + Arrays.toString(p1));
    System.out.println("0..2 -> " + rangeSum(p1, 0, 2));
    System.out.println("1..3 -> " + rangeSum(p1, 1, 3));
    System.out.println("2..4 -> " + rangeSum(p1, 2, 4));
    System.out.println("3..3 -> " + rangeSum(p1, 3, 3));

    int[] p2 = BuildPrefix(new int[]{-5, 3, -2, 7});
    System.out.println("neg 1..2 -> " + rangeSum(p2, 1, 2));

    try {
        System.out.println("invalid -> " + rangeSum(p1, 3, 1));
    } catch (IllegalArgumentException e) {
        System.out.println("invalid -> caught: " + e.getMessage());
    }
}
}
