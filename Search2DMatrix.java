
public class Search2DMatrix {

    static boolean searchMatrix(int[][] matrix, int target) {
        if (matrix == null) {
            throw new IllegalArgumentException("Matrix is NULL");
        } else if (matrix.length == 0 || matrix[0].length == 0) {
            return false;
        }
        int m = matrix.length;
        int n = matrix[0].length;
        int l = 0;
        int r = m * n - 1;
        int mid = 0;

        while (l <= r) {
            mid = l + (r - l) / 2;

            int val = matrix[mid / n][mid % n];

            if (val == target) {
                return true;
            } else if (val < target) {
                l = mid + 1;
            } else if (val > target) {
                r = mid - 1;
            }
        }
        return false;
    }

    public void main(String[] args) {
        System.out.println("empty -> " + searchMatrix(new int[][]{{}}, 7));
        System.out.println("normal -> " + searchMatrix(new int[][]{{1}}, 1));
        System.out.println("absent -> " + searchMatrix(new int[][]{{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 3));
        System.out.println("non existant -> " + searchMatrix(new int[][]{{1, 3, 5, 6}, {10, 11, 16, 20}, {23, 30, 34, 60}}, 13));
        try {
            System.out.println("null -> " + searchMatrix(null, 7));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
