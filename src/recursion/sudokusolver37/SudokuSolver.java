package recursion.sudokusolver37;

public class SudokuSolver {

    public void solveSudoku(char[][] board) {

        backTrack(0,0,board);
    }

    private boolean backTrack(int row,int col, char[][] board)
    {
        if(row==9) return true;

        int nextRow = row;
        int nextCol = col+1;
        if(nextCol == 9) {
            nextRow++;
            nextCol = 0;
        }

        if(board[row][col] != '.')
        {
            return backTrack(nextRow, nextCol, board);
        }

        for(char num='1'; num<='9';num++)
        {
            if(isSafe(row,col,num,board))
            {
                board[row][col] = num;
                if(backTrack(nextRow,nextCol,board))
                    return true;
                board[row][col] = '.';
            }
        }
        return false;

    }

    private boolean isSafe(int row, int col,char digit, char[][] board)
    {
        for(int i=0;i<9;i++)
        {
            if(board[row][i]==digit)
                return false;

            else if(board[i][col] == digit)
                return false;

            int boardRow = (row/3)*3 + i/3;
            int boardCol = (col/3)*3 + i%3;
            if(board[boardRow][boardCol]==digit) return false;
        }
        return true;
    }

}
