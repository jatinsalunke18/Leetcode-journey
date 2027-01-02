class Solution {
    void helper(int n, int r, List<List<String>> ans, char[][] chess) {
        if (r == n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(chess[i]));
            }

            ans.add(temp);
            return;
        }

        for (int c = 0; c < n; c++) {
            if (chess[r][c] == '.') {
                if (isPlace(r, c, chess, chess.length)) {
                    chess[r][c] = 'Q';
                    helper(n, r + 1, ans, chess);
                    chess[r][c] = '.';
                }
            }
        }
    }

    public boolean isPlace(int r, int c, char[][] chess, int n) {

        for (int row = 0; row < n; row++) {
            if (chess[row][c] == 'Q') {
                return false;
            }
        }

        int cr = r - 1;
        int cc = c + 1;

        while (cr >= 0 && cc < n) {
            if (chess[cr][cc] == 'Q') {
                return false;
            }
            cr--;
            cc++;
        }
        cr = r - 1;
        cc = c - 1;
        while (cr >= 0 && cc >= 0) {
            if (chess[cr][cc] == 'Q') {
                return false;
            }
            cr--;
            cc--;
        }
        return true;
    }

    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        char[][] chess = new char[n][n];
        for (int i = 0; i < n; i++) {
            Arrays.fill(chess[i], '.');
        }
        helper(n, 0, ans, chess);
        return ans;
    }
}