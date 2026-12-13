class Solution {
    public int maxDepth(String s) {

        // Stack<Character> st = new Stack<>();
        int depth = 0;
        int maxDepth = 0;

        for(char c : s.toCharArray()){

            if(c == '('){

                // The stack size gives the current nesting depth.
                // st.push(c);
                depth++;
                maxDepth = Math.max(maxDepth, depth);

            }else if( c == ')'){
                // Remove the most recent unmatched opening parenthesis.
                // st.pop();
                depth--;
            }
        }

        return maxDepth;
        
    }
}