class Solution {
    public int change(int amount, int[] coins) {
        Arrays.sort(coins);
        int m = coins.length, n = amount+1;
        int dp[][] = new int[m][n];
        dp[m-1][n-1] = 1;
        for (int i = amount-1; i >= 0; i--) {
            if (i+coins[m-1] >= n)
                dp[m-1][i] = 0;
            else
                dp[m-1][i] = dp[m-1][i+coins[m-1]];
        }
        // for (int i = 0; i < m; i++)
        //     System.out.println(Arrays.toString(dp[i]));
        // System.out.println();
        for (int j = m-2; j >= 0; j--) {
            dp[j][n-1] = 1;
            for (int i = amount-1; i >= 0; i--) {
                if (i+coins[j] >= n)
                    dp[j][i] = 0;
                else
                    dp[j][i] = dp[j][i+coins[j]] + dp[j+1][i];
            }
        }
        // for (int i = 0; i < m; i++)
        //     System.out.println(Arrays.toString(dp[i]));
        return dp[0][0];
    }
}