import java.util.*;

class Solution {
    public String minWindow(String s, String t) {
    int m = t.length();
    int n = s.length();

    if(n<m){
        return "";
    }

    HashMap<Character,Integer> map = new HashMap<>();

    for(char ch : t.toCharArray()){
        map.put(ch,map.getOrDefault(ch,0)+1);

    }

    int left=0;
    int minlen = Integer.MAX_VALUE;
    int startIdx=0;
    int count=0;
    int right =0;

while(right< n){
    char ch = s.charAt(right);
    if(map.containsKey(ch)){
        if(map.get(ch)>0){
            count++;
        }
        map.put(ch, map.get(ch) - 1);
    }

    while(count ==m){
        if(right -left+1 <minlen){
            minlen = right-left+1;
            startIdx=left;
        }
         char leftChar = s.charAt(left);
            if (map.containsKey(leftChar)) {

                    map.put(leftChar, map.get(leftChar) + 1);

                    if (map.get(leftChar) > 0) {
                        count--;
                    }
                }
                left++;
    }
    right++;
}
 return minlen == Integer.MAX_VALUE  ? ""  : s.substring(startIdx, startIdx + minlen);
        
    }
}