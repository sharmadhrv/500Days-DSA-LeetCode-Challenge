package graphs.numberofdistinctisland694;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DistinctIslands {

    private class Pair{
        int row;
        int col;

        Pair(int r, int c)
        {
            this.row = r;
            this.col = c;
        }

    }

    public int numDistinctIslands(int[][] grid) {

        int row = grid.length;
        int col = grid[0].length;

        boolean[][] visited  = new boolean[grid.length][grid[0].length];

        Set<List<String>> set = new HashSet<>();
        for(int i =0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                List<Pair> list = new ArrayList<>();
                if(grid[i][j]==1 && !visited[i][j]) {
                    dfs(grid, visited, i, j, list);

                    List<String> temp = new ArrayList<>();
                    Pair ref = list.get(0);
                    int refRow = ref.row;
                    int refCol = ref.col;
                    for (Pair p : list) {
                        temp.add((p.row - refRow) + "," + (p.col - refCol));
                    }
                    set.add(temp);
                }
            }
        }
        return set.size();
    }

    private void dfs(int[][] grid, boolean[][] visited, int row, int col, List<Pair> list)
    {
        visited[row][col] = true;
        list.add(new Pair(row,col));

        int[] rowList = {-1,1,0,0};
        int[] colList = {0,0,-1,1};

        for(int adj = 0;adj<4;adj++)
        {
            int ro = row+rowList[adj];
            int co = col + colList[adj];

            if(ro>=0 && ro< grid.length && co>=0 && co< grid[0].length
            && grid[ro][co] == 1 && !visited[ro][co])
                dfs(grid,visited,ro,co,list);
        }
    }
}
