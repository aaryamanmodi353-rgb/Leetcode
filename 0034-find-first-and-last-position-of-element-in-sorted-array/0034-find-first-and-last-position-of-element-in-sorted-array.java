class Solution {
    public int[] searchRange(int[] nums, int target) {

        int resMin = Integer.MAX_VALUE;
        int resMax = Integer.MIN_VALUE;

        int low = 0;
        int high = nums.length - 1;


        while(low <= high){

            int val = (low + high) / 2;

            if(nums[val] == target){

                resMin = Math.min(val, resMin);
                high = val - 1;
                
            }
            
            else if(nums[val] < target){
                low = val + 1;
            }

            else{
                high = val - 1;
            }

            
        }

        low = 0;
        high = nums.length - 1;

        while(low <= high){
            int val = (low + high) / 2;

           if(nums[val] == target){

            resMax = Math.max(val, resMax);
            low = val + 1;
             
           }

           else if(nums[val] < target){
            low = val + 1;
           }

           else{
            high = val - 1;
           }       

           
        }

        if(resMin == Integer.MAX_VALUE || resMax == Integer.MIN_VALUE){
            return new int[]{-1, -1};
        }

        return new int[]{resMin, resMax};
        
    }
}