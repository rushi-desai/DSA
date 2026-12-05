
class Solution {

    public int findMax(int[][] mat, int col) {

        int maxRow = 0;

        for (int row = 1; row < mat.length; row++) {

            if (mat[row][col] > mat[maxRow][col]) {
                maxRow = row;
            }
        }

        return maxRow;
    }

    public int[] findPeakGrid(int[][] mat) {

        int n = mat.length;
        int m = mat[0].length;

        int low = 0;
        int high = m - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

           
            int maxRow = findMax(mat, mid);

            int left = (mid - 1 >= 0) ? mat[maxRow][mid - 1] : -1;

            int right = (mid + 1 < m) ? mat[maxRow][mid + 1] : -1;

       
            if (mat[maxRow][mid] > left &&
                mat[maxRow][mid] > right) {

                return new int[]{maxRow, mid};
            }

            else if (right > mat[maxRow][mid]) {

                low = mid + 1;
            }

            else {

                high = mid - 1;
            }
        }

        return new int[]{-1, -1};
    }
}
