import java.util.HashSet;

public class ContainsDuplicateBlind{
    static boolean containsDuplicate(int[] nums){
        if(nums == null){
            throw new IllegalArgumentException("Array must not be Empty or null");
        }
        else if(nums.length == 0){
            return false;
        }
        
        HashSet<Integer> seen = new HashSet<>();
        for(int i = 0;i<nums.length;i++){
            if(seen.contains(nums[i])){
                return true;
            }
            else{
                seen.add(nums[i]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println("dup -> " + containsDuplicate(new int[]{1, 2, 3, 1}));
        System.out.println("unique -> " + containsDuplicate(new int[]{1, 2, 3, 4}));
        System.out.println("neg dup -> " + containsDuplicate(new int[]{-2, -2}));
        System.out.println("single -> " + containsDuplicate(new int[]{7}));
        System.out.println("empty -> " + containsDuplicate(new int[]{}));
    try {
        System.out.println("null -> " + containsDuplicate(null));
    } catch (IllegalArgumentException e) {
        System.out.println("null -> caught: " + e.getMessage());
    }
}
}