class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int n = nums.length;
        int L=0;
        int minlength=Integer.MAX_VALUE;;
        int sum=0;

        for(int R=0;R<n;R++){
          sum+=nums[R];

          while(sum >= target){
            minlength = Math.min(minlength,R-L+1);
            sum-=nums[L];
            L++;
          }
         
        }
         return minlength == Integer.MAX_VALUE ? 0 : minlength;
    }
}