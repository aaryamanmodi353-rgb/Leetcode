class Solution {
    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int right = 0;

        int sum = 0;
        int maxSum = Integer.MAX_VALUE;


        while(right < nums.length){

            sum += nums[right];
            right++;

            while(sum >= target){
                maxSum = Math.min(right - left, maxSum);
                sum -= nums[left];
                left++;
               
            }

         
            
        }

        if(maxSum == Integer.MAX_VALUE){

            return 0;

        }

        return maxSum;
        
    }
}