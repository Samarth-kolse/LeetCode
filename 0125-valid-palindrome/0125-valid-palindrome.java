class Solution {
    private boolean solve(String s, int i, int j) {
        if (i >= j) {
            return true;
        }

        char left = s.charAt(i);
        char right = s.charAt(j);

        if (!Character.isLetterOrDigit(left)) {
            return solve(s, i + 1, j);
        }
        if (!Character.isLetterOrDigit(right)) {
            return solve(s, i, j - 1);
        }

        if (Character.toLowerCase(left) != Character.toLowerCase(right)) {
            return false;
        }

        return solve(s, i + 1, j - 1);
    }

    public boolean isPalindrome(String s) {
        return solve(s, 0, s.length() - 1);
    }
}