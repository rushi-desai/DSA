class Solution {
    public int trap(int[] height) {
        int n = height.length;

int left = 0;
int right = n-1;


int leftmax=0;
int rightmax=0;

int totalwater =0;


while(left<right){

if(height[left]<height[right]){

if(leftmax<=height[left]){
leftmax=height[left];
}else{

totalwater+= leftmax-height[left];

}
left++;




}else{

if(height[right]>=rightmax){
rightmax=height[right];

}else{
totalwater+=rightmax-height[right];

}

right--;
}




}

return totalwater;
        
    }
}