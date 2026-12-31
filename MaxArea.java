
public class MaxArea {

    static int maxArea(int[] height) {
        if (height == null) {
            throw new IllegalArgumentException("NO HEIGHT TO MEASURE");
        } else if (height.length == 0) {
            return 0;
        }

        int l = 0;
        int r = height.length - 1;
        int maxwater = 0;

        while (l < r) {
            int width = r - l;
            int h = Math.min(height[l], height[r]);
            int CurrentWater = width * h;

            maxwater = Math.max(CurrentWater, maxwater);
            if (height[l] < height[r]) {
                l++;
            } else {
                r--;
            }
        }
        return maxwater;
    }

    public static void main(String[] args) {
        System.out.println("empty ->" + maxArea(new int[]{}));
        System.out.println("normal ->" + maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        System.out.println("same ->" + maxArea(new int[]{1, 1}));
        System.out.println("single entry ->" + maxArea(new int[]{5}));

        try {
            System.out.println("null ->" + maxArea(null));
        } catch (IllegalArgumentException e) {
            System.out.println("null caught" + e.getMessage());
        }
    }
}
