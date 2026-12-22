class Solution {
    public int[][] updateMatrix(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        int[][] ans = new int[n][m];
        Queue<Pair> que = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (mat[i][j] == 0) {
                    ans[i][j] = 0;
                    que.offer(new Pair(i, j));
                } else {
                    ans[i][j] = -1;
                }
            }
        }

        int[] dRow = {-1, 1, 0, 0};
        int[] dCol = {0, 0, -1, 1};

        while (!que.isEmpty()) {
            Pair curr = que.remove();
            int row = curr.row;
            int col = curr.col;

            for (int k = 0; k < 4; k++) {
                int r = row + dRow[k];
                int c = col + dCol[k];

                if (isValid(n, m, r, c) && ans[r][c] == -1) {
                    ans[r][c] = ans[row][col] + 1;
                    que.offer(new Pair(r, c));
                }
            }
        }

        return ans;
    }

    private boolean isValid(int n, int m, int i, int j) {
        return i >= 0 && i < n && j >= 0 && j < m;
    }

    static class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }
}