class Solution {
    public String reverseParentheses(String s) {
        // (ed(et(oc))el)
        // etco -> octe   edocteel   leetcode
        // (ed(et(oc))el)
        // ( e d ( e t ( o c
        // while stack.peek() != (
        // stack -> ( e d ( e t c o
        // pop c o -> temp = co
        // push o c
        // stack -> ( e d ( e t o c
        // pop t e o c -> temp = t e o c
        // push c o e t
        
        Stack<Character> stack = new Stack<>();
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ')') {
                StringBuilder temp = new StringBuilder();

                while (stack.peek() != '(') {
                    temp.append(stack.pop());
                }

                stack.pop(); // remove '('

                for (int j = 0; j < temp.length(); j++) {
                    stack.push(temp.charAt(j));
                }
            } else {
                stack.push(s.charAt(i));
            }
        }
        while (!stack.isEmpty()) {
            sb.insert(0, stack.pop());
        }

        return sb.toString();
    }
}
