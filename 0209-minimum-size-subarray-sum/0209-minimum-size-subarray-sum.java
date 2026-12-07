class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int right = 0;

        int sum = 0;
        int len = Integer.MAX_VALUE;


        while(right < nums.length){

            sum += nums[right];
            right++;

            while(sum >= target){
                len = Math.min(right - left, len);
                sum -= nums[left];
                left++;
               
            }

         
            
        }

        if(len == Integer.MAX_VALUE){

            return 0;

        }

        return len;
        
    }
}