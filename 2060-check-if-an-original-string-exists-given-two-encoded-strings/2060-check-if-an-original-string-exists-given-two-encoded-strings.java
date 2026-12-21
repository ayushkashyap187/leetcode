class Solution {
    int[][][] dp;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        dp = new int[n + 1][m + 1][4001];

        for (int[][] arr : dp) {
            for (int[] ar : arr) {
                Arrays.fill(ar, -1);
            }
        }

        return dfs(0, 0, 0, s1, s2);
    }

    boolean dfs(int i, int j, int diff, String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if (i == n && j == m) return diff == 0;

        if (dp[i][j][diff + 2000] != -1) return dp[i][j][diff + 2000] == 1;

        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < n && k < i + 3 &&
                Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (dfs(k + 1, j, diff + num, s1, s2)) {
                    dp[i][j][diff + 2000] = 1;
                    return true;
                }
            }
        }

        if (j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < m && k < j + 3 &&
                 Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(i, k + 1, diff - num, s1, s2)) {
                    dp[i][j][diff + 2000] = 1;
                    return true;
                }
            }
        }

        if (diff > 0 && j < m &&
            Character.isLetter(s2.charAt(j))) {

            if (dfs(i, j + 1, diff - 1, s1, s2)) {
                dp[i][j][diff + 2000] = 1;
                return true;
            }
        }

        if (diff < 0 && i < n &&
            Character.isLetter(s1.charAt(i))) {

            if (dfs(i + 1, j, diff + 1, s1, s2)) {
                dp[i][j][diff + 2000] = 1;
                return true;
            }
        }

        if (diff == 0 && i < n && j < m &&
            Character.isLetter(s1.charAt(i)) &&
            Character.isLetter(s2.charAt(j)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (dfs(i + 1, j + 1, diff, s1, s2)) {
                dp[i][j][diff + 2000] = 1;
                return true;
            }
        }

        dp[i][j][diff + 2000] = 0;
        return false;
    }
}
