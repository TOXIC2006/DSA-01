class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<Mat> que = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    que.offer(new Mat(i, j));
                }
            }
        }

        int time = 0;
        int[] X = {-1, 1, 0, 0};
        int[] Y = {0, 0, -1, 1};

        while (!que.isEmpty()) {
            time++;
            int size = que.size();
            while (size != 0) {
                Mat rotten = que.remove();
                int row = rotten.row;
                int col = rotten.col;

                if (valid(row, col, n, m)) {
                    for (int k = 0; k < 4; k++) {
                        int r = row + X[k];
                        int c = col + Y[k];
                        if (valid(r, c, n, m) && grid[r][c] == 1) {
                            grid[r][c] = 2;
                            que.offer(new Mat(r, c));
                        }
                    }
                }
                size--;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    return -1;
                }
            }
        }

        return time == 0 ? 0 : time - 1;
    }

    static boolean valid(int i, int j, int n, int m) {
        return i >= 0 && i < n && j >= 0 && j < m;
    }

    static class Mat {
        int row;
        int col;

        Mat(int i, int j) {
            row = i;
            col = j;
        }
    }
}