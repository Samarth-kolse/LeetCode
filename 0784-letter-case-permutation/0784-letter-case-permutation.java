class Solution {
    public void fun(StringBuilder sb, int i, List<String> ans) {
        if (i == sb.length()) {
            ans.add(sb.toString());
            return;
        }

        char c = sb.charAt(i);
        if (c >= '0' && c <= '9') {
            fun(sb, i + 1, ans);
        } else {
            sb.setCharAt(i, Character.toUpperCase(c));
            fun(sb, i + 1, ans);

            sb.setCharAt(i, Character.toLowerCase(c));
            fun(sb, i + 1, ans);
        }
    }

    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        fun(new StringBuilder(s), 0, ans);
        return ans;
    }
}