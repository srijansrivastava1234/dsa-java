
public class BuySellStockReview {

    static int profit(int[] prices) {
        int maxprofit = 0;
        if (prices == null) {
            throw new IllegalArgumentException("No data of prices");
        } else if (prices.length == 0) {
            return 0;
        }

        int minprice = prices[0];

        if (prices.length > 0) {
            for (int i = 0; i < prices.length; i++) {
                if (prices[i] < minprice) {
                    minprice = prices[i];
                } else {
                    maxprofit = Math.max(maxprofit, prices[i] - minprice);
                }
            }
        }
        return maxprofit;
    }

    public static void main(String[] args) {
        System.out.println("basic -> " + profit(new int[]{7, 1, 5, 3, 6, 4}));
        System.out.println("desc -> " + profit(new int[]{7, 6, 4, 3, 1}));
        System.out.println("peak-early -> " + profit(new int[]{1, 5, 2}));
        System.out.println("single -> " + profit(new int[]{5}));
        System.out.println("empty -> " + profit(new int[]{}));
        try {
            System.out.println("null -> " + profit(null));
        } catch (IllegalArgumentException e) {
            System.out.println("null -> caught: " + e.getMessage());
        }
    }
}
