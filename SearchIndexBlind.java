
public class SearchIndexBlind {

    static int SearchInsert(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null");
        } else if (nums.length == 0) {
            return 0;
        }
        int l = 0;
        int r = nums.length - 1;
        int mid = 0;

        while (l <= r) {
            mid = l + (r - l) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] > target) {
                r = mid - 1;
            } else if (nums[mid] < target) {
                l = mid + 1;
            }
        }
        return l;
    }

    public static void main(String[] args) {
        System.out.println("empty -> " + SearchInsert(new int[]{}, 7));
        System.out.println("normal -> " + SearchInsert(new int[]{1, 3, 5, 6}, 5));
        System.out.println("absent -> " + SearchInsert(new int[]{1, 3, 5, 6}, 2));
        System.out.println("non existant -> " + SearchInsert(new int[]{1, 3, 5, 6}, 0));
        System.out.println("between -> " + SearchInsert(new int[]{1, 3, 5, 6}, 4));
        try {
            System.out.println("null -> " + SearchInsert(null, 7));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
