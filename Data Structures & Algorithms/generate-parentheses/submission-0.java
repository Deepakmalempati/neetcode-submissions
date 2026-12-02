class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList();
        dfs("", result, n);
        return result;
    }

    private void dfs(String str, List<String> result, int n) {
        if (n * 2 == str.length()) {
            if (valid(str)) {
                result.add(str);
            }
            return;
        }
        dfs(str + '(', result, n);
        dfs(str + ')', result, n);
    }

    private boolean valid(String str) {
        int open = 0;

        for (char i : str.toCharArray()) {
            if (i == '(') {
                open += 1;
            } else {
                open += -1;
            }
            if (open < 0)
                return false;
        }
        return open == 0;
    }
}
