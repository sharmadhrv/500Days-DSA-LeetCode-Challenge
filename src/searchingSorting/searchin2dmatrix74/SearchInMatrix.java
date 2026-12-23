package searchingSorting.searchin2dmatrix74;

public class SearchInMatrix {

    public boolean searchMatrix(int[][] matrix, int target) {
        int row = matrix.length;
        int col = matrix[0].length;

        int start = 0;
        int end = row*col-1;

        while(start<=end)
        {
            int mid = (start+end)/2;
            int midRow = mid/col;
            int midCol = mid%col;

            if(matrix[midRow][midCol] == target)
                return true;
            else if(target > matrix[midRow][midCol])
                start = mid+1;
            else end = mid-1;
        }

        return true;

    }
}
