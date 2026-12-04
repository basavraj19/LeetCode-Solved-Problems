class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        return solve(sb, ans, n, 0, 0);
    }

    private List<String> solve(StringBuilder sb, List<String> ans, int n, int open, int close) {
        if (open == n && close == n) {
            ans.add(sb.toString());
            return ans;
        }

        if (close < open) {
            sb.append(')');
            solve(sb, ans, n, open, close + 1);
            sb.deleteCharAt(sb.length() - 1);
        }

        if (open < n) {
            sb.append('(');
            solve(sb, ans, n, open + 1, close);
            sb.deleteCharAt(sb.length() - 1);
        }

        return ans;
    }
}