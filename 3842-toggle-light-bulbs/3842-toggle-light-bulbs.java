class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[100];
        Arrays.fill(arr, 0);
        for (int n : bulbs) {
            arr[n-1] += 1;
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            if (arr[i] % 2 != 0)
                ans.add(i+1);
        }
        return ans;
    }
}