class Solution {
    public int oddCells(int m, int n, int[][] indices) {
        int[][] arr = new int[m][n];

        for (int[] num : indices) {

            for (int j = 0; j < n; j++) {
                arr[num[0]][j]++;
            }

            for (int i = 0; i < m; i++) {
                arr[i][num[1]]++;
            }
        }

        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (arr[i][j] % 2 == 1) {
                    count++;
                }
            }
        }

        return count;
    }
}