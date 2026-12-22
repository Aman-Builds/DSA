class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int n = colors.length ;
        int count = 0;
        int i = 0 ;
        while(i<n)
        {
            if(colors[i]!= colors[(i+1)% n] && colors[(i + 1) % n] != colors[(i + 2) % n])
            {
                count++;
            }
            i++ ;
        }
        return count ;
    }
}