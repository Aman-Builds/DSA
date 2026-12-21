class Solution {
    public String addStrings(String num1, String num2) {
        int i = num1.length()-1 ;
        int j = num2.length()-1 ;
        
        int maxlength = Math.max(num1.length(),num2.length());

        char [] result = new char[maxlength+1] ;
        int k = result.length - 1 ;
        int carry = 0;

        while( i>= 0 || j >= 0 || carry > 0)
        {
            int digit1 = (i >= 0 ? num1.charAt(i) - '0' : 0);
            int digit2 = (j >= 0 ? num2.charAt(j) - '0' : 0);
            int sum = digit1 + digit2 + carry ;

             result[k] = (char)('0' + sum%10);
             carry = sum/10 ;
             i--;
             j--;
             k--;
        }
        int start = (result[0] == '\0' ? 1 : 0);

        return new String(result , start , result.length-start );
       
    }
}