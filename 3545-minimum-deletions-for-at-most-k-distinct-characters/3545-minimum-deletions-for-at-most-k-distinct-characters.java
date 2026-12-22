class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int remove = distinct - k;
        if (remove <= 0) return 0;

        int deletions = 0;

        while (remove > 0) {
            int min = Integer.MAX_VALUE;
            int idx = -1;

            for (int i = 0; i < 26; i++) {
                if (freq[i] > 0 && freq[i] < min) {
                    min = freq[i];
                    idx = i;
                }
            }

            deletions += freq[idx];
            freq[idx] = 0;
            remove--;
        }

        return deletions;
    }
}