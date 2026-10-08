class Solution { 
    public String removeOuterParentheses(String s) { 
        int count = 0;
        StringBuilder res = new StringBuilder();

        for(int i=0; i<s.length(); i++) { 
            char curr = s.charAt(i); 

            if(curr == '(') {
                if(count != 0) { 
                    res.append(curr); 
                }   
                count++;
            } 
            if(curr == ')') {
                count--;
                if(count != 0) { 
                    res.append(curr); 
                }   
            } 
        }

        return res.toString();
    } 
}
