import java.util.*;

class Solution {
    public int[][] findFarmland(int[][] land) {
        int m = land.length;
        int n = land[0].length;
        List<int[]> result = new ArrayList<>();

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (land[r][c] == 1) {
                    int r1 = r;
                    int c1 = c;

                    int c2 = c1;
                    while (c2 + 1 < n && land[r1][c2 + 1] == 1) {
                        c2++;
                    }

                    int r2 = r1;
                    while (r2 + 1 < m && land[r2 + 1][c1] == 1) {
                        r2++;
                    }

                    // Mark the entire rectangular group as visited
                    for (int i = r1; i <= r2; i++) {
                        for (int j = c1; j <= c2; j++) {
                            land[i][j] = 0;
                        }
                    }

                    result.add(new int[]{r1, c1, r2, c2});
                }
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}