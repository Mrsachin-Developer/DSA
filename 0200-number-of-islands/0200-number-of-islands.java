class Pair {
    int row;
    int col;

    Pair(int row, int col) {
        this.row = row;
        this.col = col;
    }
}

class Solution {

    public void bfs(int r, int c, char[][] grid, boolean[][] visited) {
        Queue<Pair> q = new LinkedList<>();
        visited[r][c] = true;
        q.offer(new Pair(r, c));
        int[] delRow = { -1, 1, 0, 0 };
        int[] delCol = { 0, 0, -1, 1 };
        while (!q.isEmpty()) {
            Pair node = q.poll();
            for (int i = 0; i < 4; i++) {

                int nr = node.row + delRow[i];
                int nc = node.col + delCol[i];

                if ((nr >= 0 && nr < grid.length) && (nc >= 0 && nc < grid[0].length) && grid[nr][nc] == '1'
                        && !visited[nr][nc]) {

                    visited[nr][nc] = true;
                    q.offer(new Pair(nr, nc));
                }

            }
        }
    }

    public int numIslands(char[][] grid) {
        int row = grid.length;
        int col = grid[0].length;

        int numof = 0;
        boolean[][] visited = new boolean[row][col];

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                if (!visited[i][j] && grid[i][j] == '1') {
                    numof++;

                    bfs(i, j, grid, visited);
                }

            }
        }
        return numof;

    }
}