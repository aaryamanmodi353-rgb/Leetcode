class Solution {
    public int majorityElement(int[] nums) {

        int res = 0;
        int count = 0;


        int i = 0;
        for(i = 0; i < nums.length; i++){
            if(count == 0){
                res = nums[i];
                count = 1;
                continue;
            }

            if(nums[i] == res){
                count++;
            }
            else{
                count--;
            }
        }

        return res;
        
    }
}