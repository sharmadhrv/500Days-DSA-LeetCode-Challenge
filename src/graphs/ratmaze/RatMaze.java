package graphs.ratmaze;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RatMaze {

    public ArrayList<String> ratInMaze(int[][] maze) {
        ArrayList<String> ans = new ArrayList<>();

        int row = maze.length;;
        int col = maze[0].length;
        boolean[][] pathVisited = new boolean[row][col];

                if( maze[0][0] == 1 && maze[row-1][col-1]==1)
                {
                    dfs(0,0,maze,pathVisited,"",ans);
                }
        Collections.sort(ans);
        return ans;
    }

    private void dfs(int row, int col, int[][] maze, boolean[][] pathVisited, String path,
                     List<String> ans)
    {
        pathVisited[row][col] = true;

        if(row == maze.length-1 && col == maze[0].length-1)
        {
            ans.add(path);
            pathVisited[row][col] = false;
            return ;
        }

        int[] rowList = {-1,1,0,0};
        int[] colList = {0,0,-1,1};
        char[] direction = {'U','D','L','R'};

        for(int d =0;d<4;d++) {

            int adjRow, adjCol;
            adjRow = row + rowList[d];
            adjCol = col + colList[d];

            if (adjRow >= 0 && adjRow < maze.length && adjCol >= 0 && adjCol < maze[0].length &&
                    maze[adjRow][adjCol] == 1 && !pathVisited[adjRow][adjCol]) {

                dfs(adjRow, adjCol, maze, pathVisited, path + direction[d], ans);
            }
        }
        pathVisited[row][col] = false;
    }
}
