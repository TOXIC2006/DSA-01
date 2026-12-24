class Solution {
    public void solve(char[][] boa) {
        int n = boa.length;
        int m = boa[0].length;
        Queue<Mat> que = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (isbound(n, m, i, j) && boa[i][j] == 'O') {
                    boa[i][j] = '*';
                    que.add(new Mat(i, j));
                }
            }
        }

        int[] X = { -1, 1, 0, 0 };
        int[] Y = { 0, 0, -1, 1 };

        while (!que.isEmpty()) {
            Mat curr = que.poll();
            int r = curr.n;
            int c = curr.m;

            for (int k = 0; k < 4; k++) {
                int ro = r + X[k];
                int col = c + Y[k];
                if (isvalid(n, m, ro, col) && boa[ro][col] == 'O') {
                    boa[ro][col] = '*';
                    que.add(new Mat(ro, col));
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (boa[i][j] == 'O') {
                    boa[i][j] = 'X';
                } else if (boa[i][j] == '*') {
                    boa[i][j] = 'O';
                }
            }
        }
    }

    static boolean isvalid(int n, int m, int i, int j) {
        if (i >= 0 && i < n && j >= 0 && j < m) {
            return true;
        }
        return false;
    }

    static class Mat {
        int n;
        int m;

        Mat(int n, int m) {
            this.n = n;
            this.m = m;
        }
    }

    static boolean isbound(int n, int m, int i, int j) {
        int[] X = { -1, 1, 0, 0 };
        int[] Y = { 0, 0, -1, 1 };
        for (int k = 0; k < 4; k++) {
            int ro = i + X[k];
            int col = j + Y[k];
            if (!isvalid(n, m, ro, col)) {
                return true;
            }
        }
        return false;
    }
}