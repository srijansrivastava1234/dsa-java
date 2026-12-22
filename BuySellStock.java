public class BuySellStock {

    static int profit(int[] prices) {
        int maxprofit = 0;
        if (prices == null) {
            throw new IllegalArgumentException("No data of prices");
        }
        else if (prices.length == 0) {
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
        int[] prices = null;
        System.out.println(profit(prices));
    }

}
