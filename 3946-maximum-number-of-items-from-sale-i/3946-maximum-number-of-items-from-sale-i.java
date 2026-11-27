class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int cheapest = Integer.MAX_VALUE;
        for (int[] item : items) {
            cheapest = Math.min(cheapest, item[1]);
        }

        int[] dp = new int[budget + 1];
        for (int money = 0; money <= budget; money++) {
            dp[money] = money / cheapest;
        }

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int copies = 0;
            for (int[] other : items) {
                if (other[0] % factor == 0) {
                    copies++;
                }
            }
            for (int money = budget; money >= price; money--) {
                dp[money] = Math.max(dp[money], dp[money - price] + copies);
            }
        }

        return dp[budget];
    }
}