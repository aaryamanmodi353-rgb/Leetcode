class Solution {
    public int removeDuplicates(int[] nums) {

        int left = 0;
        int right = 1;
        int m = 1;

        int count = 1;

        while(right < nums.length){

            if(nums[left] != nums[right]){
                left = right;

                nums[m++] = nums[left];
                count++;
            }

            right++;
        }

        return count;
        
    }
}