class Pair {

    int row;
    int col;

    Pair(int r, int c) {
        this.row = r;
        this.col = c;
    }
}

class Solution {
    public int numEnclaves(int[][] grid) {
        int r = grid.length;
        int c = grid[0].length;

        Queue<Pair> q = new LinkedList<>();
        int visited[][] = new int[r][c];

        for (int i = 0; i < c; i++) {

            if (grid[0][i] == 1 && visited[0][i] == 0) {
                q.offer(new Pair(0, i));
                visited[0][i] = 1;

            }
            if (grid[r - 1][i] == 1 && visited[r - 1][i] == 0) {
                q.add(new Pair(r - 1, i));
                visited[r - 1][i] = 1;
            }
        }

        for (int j = 0; j < r; j++) {
            if (grid[j][0] == 1 && visited[j][0] == 0) {
                visited[j][0] = 1;
                q.offer(new Pair(j, 0));
            }

            if (grid[j][c-1] == 1 && visited[j][c-1] ==0) {
                visited[j][c-1] = 1;
                q.offer(new Pair(j, c-1));
            }
        }

        int[] drow = { -1, 0, 1, 0 };
        int[] dcol = { 0, 1, 0, -1 };

        while (!q.isEmpty()) {

            Pair node = q.poll();
            int row = node.row;
            int col = node.col;

            for (int i = 0; i < 4; i++) {
                int nr = row + drow[i];
                int nc = col + dcol[i];

                if (nr < r && nr >= 0 && nc < c && nc >= 0 && visited[nr][nc] == 0 && grid[nr][nc] == 1) {
                    q.offer(new Pair(nr, nc));

                    visited[nr][nc] = 1;
                }
            }
        }

        int cnt = 0;

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

                if (grid[i][j] == 1 && visited[i][j] == 0) {
                    cnt++;
                }
            }
        }
        return cnt;
    }

}
