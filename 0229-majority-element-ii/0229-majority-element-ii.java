import java.util.*;

class Solution {
    public List<Integer> majorityElement(int[] nums) {
        
    int candidate1 = nums[0];
    int candidate2 = nums[0];


    int count1 =0;
     int count2 =0;

     for(int value:nums){

     if(candidate1 ==value){
        count1++;
     }else if(candidate2==value){
        count2++;
     }else if(count1== 0){
        candidate1=value;
       count1=1;

     }else if(count2==0){
      candidate2=value;
      count2=1;
     } else{
        count1--;
        count2--;

     }

     }


     int varified1 =0;
     int varified2 =0;


     for(int val:nums){

if(candidate1 == val){
     varified1++;
}else if(candidate2 == val){
     varified2++;
}
     }
int threshold = nums.length/3;
List<Integer> list = new ArrayList<>();


if(varified1> threshold){
list.add(candidate1);

     }
     
    if(candidate2 != candidate1 &&varified2>threshold){
        list.add(candidate2);
     }


return list;

    }
}