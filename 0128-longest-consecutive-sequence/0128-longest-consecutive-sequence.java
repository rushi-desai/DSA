import java.util.HashSet;
import java.util.Set;

class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> set = new HashSet<>();

        int longestlength =0;
        for(int value:nums){
            set.add( value);
        }



        for(int val:set){
            if(set.contains(val-1)){
                continue;
            }

        
        int currentlength=1;
        int nextval=val+1;

        while(set.contains(nextval)){
         currentlength++;
         nextval++;
        }

       longestlength=Math.max(longestlength,currentlength);


        }
        return longestlength;

        }
        
    
}