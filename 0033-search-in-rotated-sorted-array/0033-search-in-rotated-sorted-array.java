class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int low =0;
        int high= n-1;

        while(low<=high){
       int mid = low +(high-low)/2;

       if(nums[mid]== target){
           return mid;
       }

     if(nums[low]<= nums[mid]){
           
       //we dirst find in left part
       if(nums[low]<=target && target < nums[mid]){
        high = mid-1;
       }else{
        low = mid + 1;
       }

        
     }else{
          //now right part
       if(nums[mid]<target && target <= nums[high]){
        low=mid+1;
       }else{
        high=mid-1;
       }
     }
        }

       return -1; 
    }
}