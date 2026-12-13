class Solution {
    public int maxDepth(String s) {

        Stack<Character> st = new Stack<>();
        int maxDepth = 0;

        for(char c : s.toCharArray()){

            if(c == '('){

                // The stack size gives the current nesting depth.
                st.push(c);
                maxDepth = Math.max(maxDepth, st.size());

            }else if( c == ')'){
                // Remove the most recent unmatched opening parenthesis.
                st.pop();
            }
        }

        return maxDepth;
        
    }
}