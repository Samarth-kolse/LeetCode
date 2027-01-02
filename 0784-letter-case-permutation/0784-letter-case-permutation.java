class Solution {
    public void fun(char[] arr, int i, List<String> ans) {
        if (i == arr.length) {
            ans.add(new String(arr));
            return;
        }
        if (arr[i] >= '0' && arr[i] <= '9') {
            fun(arr, i + 1, ans);
        } else {
            arr[i] = Character.toUpperCase(arr[i]);
            fun(arr, i + 1, ans);

            arr[i] = Character.toLowerCase(arr[i]);
            fun(arr, i + 1, ans);
        }
    }

    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        fun(s.toCharArray(), 0, ans);
        return ans;
    }
}