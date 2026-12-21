class Solution {
    public String addStrings(String num1, String num2) {

        // Start from the last digit of both strings
        // because addition is done from right to left
        int i = num1.length()-1 ;
        int j = num2.length()-1 ;

        // First we need to get the maximum length of both the strings
        // so that we can make a resulting maxLength + 1 array.
        // +1 is needed because addition can create an extra digit.
        // Example: 999 + 1 = 1000
        int maxLength = Math.max(num1.length() , num2.length());
        

        // Create a character array to store the result.
        // We use maxLength + 1 because the answer can have
        // one extra digit due to carry.

        char result [] = new char[maxLength+1];

        // k points to the last position of the result array.
        // We will fill the result from right to left.
        int k = result.length-1 ;

        //carry stores the value needs to be carried to the next digit 
        int carry = 0 ;

        while( i >= 0 || j >=0 || carry > 0)
        {

            // Convert the current character of num1 into an integer digit.
            // If i < 0, num1 has no digits left, so use 0.
            //
            // Example:
            // '7' - '0' = 7
           int digit1 = (i>=0) ? num1.charAt(i)-'0': 0 ;
           int digit2 = (j>=0) ? num2.charAt(j)-'0' : 0 ;

           int sum = digit1 + digit2 + carry ;
           

           // sum % 10 gives the current digit that should be stored.
            //
            // Example:
            // 13 % 10 = 3
            //
            // '0' is added to convert the integer digit into
            // its corresponding character.
            //
            // Example:
            // '0' + 3 = '3'
           result[k] = (char) ('0' + (sum % 10)); 

           carry = sum / 10 ;
           i--;
           j--;
           k--;
        }

        // We created the result array with one extra position.
        // If result[0] is '\0', it means that extra position was not used.
        //
        // Example:
        // [\0, 5, 3, 3] → skip index 0
        // [1, 0, 0, 0] → use index 0
        int start = (result[0] == '\0')? 1 : 0 ;

        return new String( result , start , result.length - start );
    }
}