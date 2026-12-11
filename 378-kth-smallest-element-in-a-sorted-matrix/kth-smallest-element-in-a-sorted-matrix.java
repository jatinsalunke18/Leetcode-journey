class Solution {
    public int count(int[][] matrix,int k){
        int count = 0;
        for(int row=0;row<matrix.length;row++){
            int col = matrix.length-1;
            while(col>=0 && matrix[row][col]>k) col--;
            count += col+1;
        }
        return count;
    }
    public int kthSmallest(int[][] matrix, int k) {
        int low = matrix[0][0];
        int high = matrix[matrix.length-1][matrix.length-1];
        while (low < high) {
            int mid = low + (high - low) / 2;

            if (count(matrix, mid) < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        return low;
    }
}