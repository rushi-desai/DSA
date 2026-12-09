class Solution {
    public int numberOfSubarrays(int[] nums, int k) {
           return countAtMost(nums, k)
             -  countAtMost(nums, k - 1);
        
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
            currentSum +=nums[right] %2;

        while(currentSum > goal){
            currentSum -= nums[left]%2;
            left++;
        }
        count+=right -left+1;
        right++;
        }
        return count;     
    }


}


