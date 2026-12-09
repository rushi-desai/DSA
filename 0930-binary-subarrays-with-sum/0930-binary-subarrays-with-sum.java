class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return countAtMost(nums, goal)
             -  countAtMost(nums, goal - 1);
   
    }
  
      public int  countAtMost(int[] nums, int goal) {
        
             if(goal<0){
            return 0;
        }

        int left =0;
        int right=0;
        int currentSum=0;
        int count =0;

        while(right < nums.length){
            currentSum +=nums[right];

        while(currentSum > goal){
            currentSum -= nums[left];
            left++;
        }
        count+=right -left+1;
        right++;
        }
        return count;     
    }


}

