class Solution {
    public int removeDuplicates(int[] nums) {

        int right = 1;
        int m = 1 ;

        int count = 1;


     

        while(right < nums.length){

           if(nums[right] != nums[right - 1]){

            nums[m++] = nums[right];
            count++;
            
           }

           right++;




        }

        return count;

        
    }
}