class Solution {
    public void moveZeroes(int[] nums) {

        int m = 0;

        int i = 0;
        for(i = 0; i < nums.length; i++){

            if(nums[i] != 0){
                nums[m++] = nums[i];
            }

        }

        for(i = m; i < nums.length; i++){

            nums[m++] = 0;
        }
        
    }
}