class Solution {
    public int numberOfSubstrings(String s) {
        int n = s.length();

        if(n<3){
            return 0;
        }
         int[] frequency = new int[3];
         int l =0;
        int count =0;

      
        
            for(int r=0;r<n;r++){
                frequency[s.charAt(r)-'a']++;
                   while (
                    frequency[0] > 0 &&
                    frequency[1] > 0 &&
                    frequency[2] > 0
                ) {
                    count += n - r;
                      frequency[s.charAt(l)-'a']--;
                    l++;
                }
            
        }
        return count;
    }
}