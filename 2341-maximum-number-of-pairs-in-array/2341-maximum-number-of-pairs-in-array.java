import java.util.*;
class Solution {

    public int[] numberOfPairs(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n= nums.length;

        int pairs=0;
        int leftover=0;

        for(int i=0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (int freq : map.values()) {
            pairs += freq / 2;
            leftover += freq % 2;
        }

        
        return new int[]{pairs,leftover};
    }
}