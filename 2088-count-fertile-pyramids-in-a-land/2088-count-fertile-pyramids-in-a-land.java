class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;

        // 1. Regular pyramids: apex at (r, c), expanding downward
        int[][] down = new int[m][n];
        for (int r = m - 1; r >= 0; r--) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    down[r][c] = 0;
                } else if (r + 1 < m && c - 1 >= 0 && c + 1 < n) {
                    int minBelow = Math.min(
                        down[r + 1][c],
                        Math.min(down[r + 1][c - 1], down[r + 1][c + 1])
                    );
                    down[r][c] = 1 + minBelow;
                } else {
                    down[r][c] = 1;
                }

                if (down[r][c] > 1) {
                    ans += down[r][c] - 1;
                }
            }
        }

        // 2. Inverse pyramids: apex at (r, c), expanding upward
        int[][] up = new int[m][n];
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 0) {
                    up[r][c] = 0;
                } else if (r - 1 >= 0 && c - 1 >= 0 && c + 1 < n) {
                    int minAbove = Math.min(
                        up[r - 1][c],
                        Math.min(up[r - 1][c - 1], up[r - 1][c + 1])
                    );
                    up[r][c] = 1 + minAbove;
                } else {
                    up[r][c] = 1;
                }

                if (up[r][c] > 1) {
                    ans += up[r][c] - 1;
                }
            }
        }

        return ans;
    }
}