class Solution {
    public int romanToInt(String s) {

        Map<Character, Integer> romanValues = new HashMap<>();

        
        romanValues.put('I', 1);
        romanValues.put('V', 5);
        romanValues.put('X', 10);
        romanValues.put('L', 50);
        romanValues.put('C', 100);
        romanValues.put('D', 500);
        romanValues.put('M', 1000);

        int result = 0;

         // Visit every symbol in the Roman numeral.
        for(int i = 0; i < s.length(); i++){

            
            int currentValue = romanValues.get(s.charAt(i));

            /*
                Subtract the current value when a larger
                Roman symbol appears immediately after it.
            */
            if((i + 1) < s.length() && currentValue < romanValues.get(s.charAt(i + 1))){

                result -= currentValue;

            // Add the current value in every other case.   
            }else{

                result += currentValue;
            }

        }

        return result;

    }
}