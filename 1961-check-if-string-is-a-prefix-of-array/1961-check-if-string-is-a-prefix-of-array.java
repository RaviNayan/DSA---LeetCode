class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int ind = 0;

        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (ind >= s.length() || s.charAt(ind) != word.charAt(i))
                    return false;

                ind++;
            }

            if (ind == s.length())
                return true;
        }

        return false;
    }
}