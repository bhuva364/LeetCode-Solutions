class Solution {
    public int kthSmallest(int[][] matrix, int k) {
         int rows = matrix.length;
        int cols = matrix[0].length;
        int[] result = new int[rows * cols];
        int index = 0;

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[index++] = matrix[i][j];
            }
        }
        Arrays.sort(result);
        return result[k-1];
    }
}