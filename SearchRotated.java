
public class SearchRotated {

    static int search(int[] nums, int target) {
        if (nums == null) {
            throw new IllegalArgumentException("NO ELEMENT TO SEARCH");
        } else if (nums.length == 0) {
            return -1;
        }

        int l = 0;
        int r = nums.length - 1;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[l] <= nums[mid]) {
                if (nums[l] <= target && target < nums[mid]) {
                    r = mid - 1;
                } else {
                    l = mid + 1;
                }
            } else {
                if (nums[mid] < target && nums[r] >= target) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println("empty -> " + search(new int[]{}, 4));
        System.out.println("missing -> " + search(new int[]{5, 6, 7, 0, 1, 2, 3}, 4));
        System.out.println("left-edge -> " + search(new int[]{4, 5, 6, 7, 0, 2, 3}, 4));
        System.out.println("right-edge -> " + search(new int[]{5, 6, 7, 8, 9, 1, 2, 3, 4}, 4));
        System.out.println("rotated-right -> " + search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        try {
            System.out.println("null -> " + search(null, 4));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
