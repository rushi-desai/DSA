class Solution {
    public int findDuplicate(int[] nums) {

        int n = nums.length;
        
        for(int i=0;i<n;i++){
           int element= nums[i];
          int currentIndex = nums[i]-1;

            if(nums[currentIndex]!=element ){
                     int temp=nums[currentIndex];
                     nums[currentIndex]=element;
                     nums[i] = temp;
                i--;
            } 
        }



        for(int i=0;i<n;i++){
            if(nums[i]!=i+1){
                return nums[i];
            }
        }
        return -1;
    }

     
}