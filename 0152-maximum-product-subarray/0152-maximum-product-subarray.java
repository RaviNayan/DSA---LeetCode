class Solution {
    public int maxProduct(int[] nums) {
        if (nums.length == 0)
            return 0;
        int max = nums[0], pref = 1, suff = 1;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            if (pref == 0)
                pref = 1;
            if (suff == 0)
                suff = 1;
            pref *= nums[i];
            suff *= nums[n - 1 - i];
            max = Math.max(max, Math.max(pref, suff));
        }
        return max;
    }
}