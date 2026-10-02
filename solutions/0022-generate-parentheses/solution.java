class Solution {
    private void helper(List<String> result, int open, int close, StringBuilder s) {
        if(open == 0 && close == 0) {
            result.add(s.toString());
            return;
        }   

        if(open>0) {
            s.append('(');
            helper(result, open-1, close, s);
            s.deleteCharAt(s.length() - 1);
        } 
        if(close>open) {
            s.append(')');
            helper(result, open, close-1, s);
            s.deleteCharAt(s.length() - 1);
        }
        
    }
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        helper(result, n, n, new StringBuilder());
        return result;
    }
}
