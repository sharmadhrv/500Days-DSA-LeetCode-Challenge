package arrays.validsudoku36;

public class ValidSudoku {

    public boolean isValidSudoku(char[][] board) {

        for(int i=0;i<9;i++)
        {
            int[] hash = new int[10];
            for(int j =0;j<9;j++)
            {
                if(board[i][j] != '.') {
                    if (hash[board[i][j] - '0'] != 0)
                        return false;
                    hash[board[i][j] - '0']++;
                }
            }
        }

        for(int col=0;col<9;col++)
        {
            int[] hash = new int[10];
            for(int row =0;row<9;row++)
            {
                if(board[row][col] != '.')
                {
                    if(hash[board[row][col]-'0'] != 0)
                        return false;

                    hash[board[row][col]-'0']++;
                }
            }
        }

        for(int row = 0;row<9;row+=3)
        {
            for(int col=0;col<9;col+=3)
            {
                int[] hash = new int[10];

                for(int r=row;r<row+3;r++)
                {
                    for(int c=col;c<col+3;c++)
                    {
                        if(board[r][c] != '.')
                        {
                            if(hash[board[r][c]-'0'] != 0)
                                return false;

                            hash[board[r][c]-'0']++;
                        }
                    }
                }
            }
        }
        return true;
    }
}
