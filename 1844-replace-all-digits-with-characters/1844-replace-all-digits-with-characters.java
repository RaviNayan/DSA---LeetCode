class Solution {
    public String replaceDigits(String s) {
        StringBuilder ns = new StringBuilder();
        ns.append(s.charAt(0));

        for (int i = 1; i < s.length(); i += 2) {
            int num = s.charAt(i) - '0';
            char ch = (char) (s.charAt(i - 1) + num);

            ns.append(ch);

            if (i + 1 < s.length()) {
                ns.append(s.charAt(i + 1));
            }
        }

        return ns.toString();
    }
}