package recursion.nqueens51;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueens {

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> ans = new ArrayList<>();

        String[][] chess = new String[n][n];

        for(int i =0;i<n;i++)
        {
            Arrays.fill(chess[i],".");
        }
        backTracking(0,chess,n,ans);
        return ans;
    }

    private void backTracking(int row,String[][] chess,int n,List<List<String>> ans)
    {
        if(row == n){
            List<String> board = new ArrayList<>();
            for(int i =0;i<n;i++)
                board.add(String.join("",chess[i]));
            ans.add(board);
            return;
        }

        for(int col = 0;col<n;col++)
        {
            if(isSafe(row,col,n,chess))
            {
                chess[row][col] = "Q";
                backTracking(row+1,chess,n,ans);
                chess[row][col] = ".";
            }
        }
    }

    private boolean isSafe(int row, int col,int n,String[][] chess)
    {
        //usi row me upper ke columns
        for(int r =row-1;r>=0;r--)
        {
            if(chess[r][col].equals("Q")) return false;
        }
        //upper left diagonal
        for(int r = row-1,c = col-1;r>=0 && c >=0 ; r--,c--)
        {
            if(chess[r][c].equals("Q")) return false;
        }

        //upper right diagonal
        for(int r = row-1,c=col+1;r>=0 && c<n; r--,c++ )
            if(chess[r][c].equals("Q")) return false;

        return true;

    }
}
