class Solution {
    public int missingNumber(int[] nums) {

        int res = 0;

        int i = 0;
        for(i = 0; i < nums.length + 1; i++){
            res = res ^ i;
        }

        for(i = 0; i < nums.length; i++){
            res = res ^ nums[i];
        }

        if(res == -1){
            return nums.length + 1;
        }

        return res;
        
    }
}