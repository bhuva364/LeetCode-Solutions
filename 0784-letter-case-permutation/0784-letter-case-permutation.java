class Solution {
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        helper(s, 0, "", ans);
        return ans;
    }

    private void helper(String s, int i, String curr, List<String> ans) {
        if (i == s.length()) {
            ans.add(curr);
            return;
        }

        char ch = s.charAt(i);
        if (Character.isLetter(ch)) {
            helper(s, i + 1, curr + Character.toLowerCase(ch), ans);
            helper(s, i + 1, curr + Character.toUpperCase(ch), ans);
        } else {
            helper(s, i + 1, curr + ch, ans);
        }
    }
}
