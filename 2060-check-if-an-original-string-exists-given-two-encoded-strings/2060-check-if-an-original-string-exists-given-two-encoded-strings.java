class Solution {
    private String s1, s2;
    private int n, m;
    private byte[][][] memo; // -1 = unknown, 0 = false, 1 = true
    private boolean[][][] visiting;
    private static final int OFFSET = 2000;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        n = s1.length();
        m = s2.length();
        memo = new byte[n + 1][m + 1][4001];
        for (int i = 0; i <= n; i++)
            for (int j = 0; j <= m; j++)
                java.util.Arrays.fill(memo[i][j], (byte) -1);
        visiting = new boolean[n + 1][m + 1][4001];
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == n && j == m) return diff == 0;
        if (diff < -2000 || diff > 2000) return false;

        int d = diff + OFFSET;
        if (memo[i][j][d] != -1) return memo[i][j][d] == 1;
        if (visiting[i][j][d]) return false; // cycle
        visiting[i][j][d] = true;

        boolean res = false;

        // 1. s1 me digit hai -> 1,2,3 digit tak padho
        if (i < n && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = 0; k < 3 && i + k < n && Character.isDigit(s1.charAt(i + k)); k++) {
                num = num * 10 + (s1.charAt(i + k) - '0');
                if (dfs(i + k + 1, j, diff + num)) { res = true; break; }
            }
        }
        // 2. s2 me digit hai
        if (!res && j < m && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = 0; k < 3 && j + k < m && Character.isDigit(s2.charAt(j + k)); k++) {
                num = num * 10 + (s2.charAt(j + k) - '0');
                if (dfs(i, j + k + 1, diff - num)) { res = true; break; }
            }
        }
        // 3. Letters match karo
        if (!res && diff == 0 && i < n && j < m
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))) {
            if (s1.charAt(i) == s2.charAt(j)) {
                res = dfs(i + 1, j + 1, 0);
            }
        }
        // 4. diff > 0 -> s2 ka letter s1 ke wildcard me absorb
        if (!res && diff > 0 && j < m && Character.isLetter(s2.charAt(j))) {
            res = dfs(i, j + 1, diff - 1);
        }
        // 5. diff < 0 -> s1 ka letter s2 ke wildcard me absorb
        if (!res && diff < 0 && i < n && Character.isLetter(s1.charAt(i))) {
            res = dfs(i + 1, j, diff + 1);
        }

        visiting[i][j][d] = false;
        memo[i][j][d] = (byte) (res ? 1 : 0);
        return res;
    }
}