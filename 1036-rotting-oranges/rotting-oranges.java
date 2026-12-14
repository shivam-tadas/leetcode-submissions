class Solution {
    public int orangesRotting(int[][] grid) {
        Deque<Integer[]> q = new ArrayDeque<>();
        int m = grid.length;
        int n = grid[0].length;
        int min;
        boolean flag = false;

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (grid[i][j] == 1) {
                    flag = true;
                }
                
        if (!flag) return 0;

        for (min = 0; min < Math.max(m,n)*Math.max(m,n); min++) {
            for (int i = 0; i < m; i++)
                for (int j = 0; j < n; j++)
                    if (grid[i][j] == 2) {
                        q.addFirst(new Integer[]{i-1, j});
                        q.addFirst(new Integer[]{i+1, j});
                        q.addFirst(new Integer[]{i, j-1});
                        q.addFirst(new Integer[]{i, j+1});
                    }
                
            while (!q.isEmpty()) {
                Integer[] pos = q.pollLast();
                if (pos[0] > -1 && pos[0] < m 
                    && pos[1] > -1 && pos[1] < n
                    && grid[pos[0]][pos[1]] == 1) {
                    // System.out.println(pos[0] + "-" + pos[1]);
                    grid[pos[0]][pos[1]] = 2;
                }
            }

            // for (int i = 0; i < m; i++)
            //     System.out.println(Arrays.toString(grid[i]));
            // System.out.println();

            flag = true;
            for (int i = 0; i < m; i++)
                for (int j = 0; j < n; j++)
                    if (grid[i][j] == 1)
                        flag = false;

            if (flag) {
                min++;
                break;
            }
        }

        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                if (grid[i][j] == 1) 
                    return -1;

        return min;
    }
}