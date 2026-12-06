class Solution {
    public String removeOuterParentheses(String s) {

        StringBuilder result = new StringBuilder();

        int counter = 0;
        for(int i = 0; i < s.length(); i++){

            // decrease the counter if closing parenthesis
            if(s.charAt(i) == ')'){

                counter--;
            }

            // add to result if counter is not 0
            if(counter != 0){

                result.append(s.charAt(i));
            }

            // increase the counter if closing parenthesis
            if(s.charAt(i) == '('){

                counter++;
            }
        }

        return result.toString();
        
    }
}