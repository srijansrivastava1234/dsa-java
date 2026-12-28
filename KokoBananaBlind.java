public class KokoBananaBlind {
    static int minEatingSpeed(int[] piles,int h){
        if(piles == null){
            throw new IllegalArgumentException("there are no banana");
        }
        else if(piles.length == 0){
            return 0;
        }

        int r = 0;
        for(int p : piles){
            r = Math.max(r,p);
        }

        int l = 1;
        int ans = r;

        while (l <= r) {
            int mid = l + (r - l) / 2;
            long hours = 0;
            for (int p : piles) {
                hours += (p + mid - 1L) / mid;
            }
            if (hours <= h) {
                ans = mid;
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        System.out.println("EMPTY" + minEatingSpeed(new int[]{1}, 8));
        System.out.println("NORMAL" + minEatingSpeed(new int[]{3, 6, 7, 11}, 8));
        System.out.println("SIMPLE" + minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 5));
        System.out.println("SIX" + minEatingSpeed(new int[]{30, 11, 23, 4, 20}, 6));
        try {
            System.out.println(minEatingSpeed(null, 8));
        } catch (IllegalArgumentException e) {
            System.out.println("invalid -> caught: " + e.getMessage());
        }
    }

}
