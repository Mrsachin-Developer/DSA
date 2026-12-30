class Pair {
    int row;
    int col;
    int tm;

    Pair(int r, int c, int t) {
        this.row = r;
        this.col = c;
        this.tm = t;
    }
}

class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int time = 0;
        int[][] visited = new int[n][m];
        Queue<Pair> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 2 && visited[i][j] == 0) {
                    q.offer(new Pair(i, j, 0));
                    visited[i][j] = 1;

                }
            }
        }

        while (!q.isEmpty()) {

            Pair node = q.poll();
            int row = node.row;
            int col = node.col;
            int tm = node.tm;

            int drow[] = { -1, 0, 1, 0 };
            int dcol[] = { 0, 1, 0, -1 };

            for (int i = 0; i < 4; i++) {
                int nr = row + drow[i];
                int nc = col + dcol[i];

                if (nr >= 0 && nr < n &&
                        nc >= 0 && nc < m &&
                        grid[nr][nc] == 1 &&
                        visited[nr][nc] == 0) {
                    time = Math.max(time, tm + 1);
                    q.offer(new Pair(nr, nc, tm + 1));
                    visited[nr][nc] = 1;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (grid[i][j] == 1 && visited[i][j] == 0) {
                    return -1;
                }
            }
        }
        return time;
    }
}