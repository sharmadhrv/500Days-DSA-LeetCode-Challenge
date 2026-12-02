package strings.wordsearch79;

public class WordSearch {

    public boolean exist(char[][] board, String word) {

        int row  = board.length;
        int col = board[0].length;

        boolean[][] visited = new boolean[row][col];//not necessary
        boolean[][] pathVisited = new boolean[row][col];

        for(int i=0;i<row;i++)
        {
            for(int j=0;j<col;j++)
            {
                if(board[i][j]==word.charAt(0))
                    if(dfs(i,j,0,board,word,visited,pathVisited))
                        return true;
            }
        }
        return false;
    }

    private boolean dfs(int row,int col, int index, char[][] board,String word, boolean[][] visited, boolean[][] pathVisited)
    {

        if(index == word.length()-1) return true;

        if(word.charAt(index) != board[row][col]) return false;

        visited[row][col] = true;
        pathVisited[row][col] = true;

       int[] rowList ={1,-1,0,0};
        int[] colList = {0,0,1,-1};

        for(int adj = 0;adj<4;adj++)
        {
            int r = row + rowList[adj];
            int c = col + colList[adj];
            if(r>=0 && r<board.length && c>=0 && c<board[0].length
            && !pathVisited[r][c] && board[r][c] == word.charAt(index+1) )
            {
                if(dfs(r,c,index+1,board,word,visited,pathVisited))
                    return true;
            }
        }
        pathVisited[row][col] = false;
        return false;
    }

}
