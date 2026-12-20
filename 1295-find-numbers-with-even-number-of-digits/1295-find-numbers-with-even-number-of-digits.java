class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        int n = nums.length;

      for(int i=0;i<n;i++){
        if(countofDigit(nums[i]) % 2 == 0 ){
            count++;
        }
      }
        return count;
    }

  public int countofDigit(int n){
    int count =0;
    while(n!=0){
        int rem = n%10;
        n = n/10;
        count++;
    }
    return count;
  }


}