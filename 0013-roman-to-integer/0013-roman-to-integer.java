class Solution {
    public int romanToInt(String s) {
        HashMap<String, Integer> mpp = new HashMap<>();

            mpp.put("M", 1000);
            mpp.put("CM", 900);
            mpp.put("D", 500);
            mpp.put("CD", 400);
            mpp.put("C", 100);
            mpp.put("XC", 90);
            mpp.put("L", 50);
            mpp.put("XL", 40);
            mpp.put("X", 10);
            mpp.put("IX", 9);
            mpp.put("V", 5);
            mpp.put("IV", 4);
            mpp.put("I", 1);

    int result = 0 ;
    int i = 0 ;

    while( i < s.length())
    {
        if( i+1 < s.length() && mpp.containsKey(s.substring(i,i+2)))
        {
            result+=mpp.get(s.substring(i,i+2));
            i+=2;
        }
        else
        {
            result+=mpp.get(s.substring(i,i+1));
            i++ ;
        }
    }
    return result ;
}
}