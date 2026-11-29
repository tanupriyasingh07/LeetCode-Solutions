class Solution {
    int[][] dp;
    public int numDistinct(String s, String t) {
        int m = s.length(), n = t.length();
        dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return countWays(0, 0, s, t);
    }

    private int countWays(int i, int j, String s, String t) {
      
        if (j == t.length()) {
            return 1;
        }
       
        if (i == s.length()) {
            return 0;
        }

        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        int skip = countWays(i + 1, j, s, t);

        int take = 0;
        if (s.charAt(i) == t.charAt(j)) {
            take = countWays(i + 1, j + 1, s, t);
        }

        dp[i][j] = take + skip;
        return dp[i][j];
    }
}