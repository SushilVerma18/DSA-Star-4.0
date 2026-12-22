
class Solution {
    public boolean possiblyEquals(String s1, String s2) {
        Boolean[][][] dp = new Boolean[41][41][2001];

        return dfs(s1, s2, 0, 0, 1000, dp);
    }

    private boolean dfs(String s1, String s2,
                        int i, int j, int diff,
                        Boolean[][][] dp) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 1000;
        }

        if (dp[i][j][diff] != null) {
            return dp[i][j][diff];
        }

        // Process numbers in s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < s1.length()
                    && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + s1.charAt(k) - '0';

                if (dfs(s1, s2, k + 1, j,
                        diff + num, dp)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // Process numbers in s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < s2.length()
                    && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + s2.charAt(k) - '0';

                if (dfs(s1, s2, i, k + 1,
                        diff - num, dp)) {
                    return dp[i][j][diff] = true;
                }
            }
        }

        // s1 has extra unmatched characters
        if (diff > 1000 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1,
                    diff - 1, dp)) {
                return dp[i][j][diff] = true;
            }
        }

        // s2 has extra unmatched characters
        if (diff < 1000 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j,
                    diff + 1, dp)) {
                return dp[i][j][diff] = true;
            }
        }

        // Both sides are aligned
        if (diff == 1000 && i < s1.length()
                && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1,
                    diff, dp)) {
                return dp[i][j][diff] = true;
            }
        }

        return dp[i][j][diff] = false;
    }
}
