class Solution {
    public int findCenter(int[][] edges) {
        for (int i = 0; i < 2; i++) {
            if (edges[0][0] == edges[1][i])
                return edges[0][0];
        }
        return edges[0][1];
    }
}