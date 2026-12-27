import java.util.*;

class Solution {
    public long findPermutationDifference(String s, String t) {
        int n = s.length();

        Map<Character, Queue<Integer>> map = new HashMap<>();

       

        for(int i =0;i<n;i++){
            char che = t.charAt(i);

            map.putIfAbsent(che , new LinkedList<>());
            map.get(che).offer(i);
        }


        long result =0;

        for(int i=0;i<n;i++){

        char che = s.charAt(i);
            int j = map.get(che).poll();

            result += Math.abs(i-j);
        }
        return result;
    }
}