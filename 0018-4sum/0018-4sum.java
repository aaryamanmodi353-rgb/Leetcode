class Solution {

    public List<Integer> addList(int nums[], int x, int y, int l, int r){
        List<Integer> lst = new ArrayList<>();
        lst.add(nums[x]);
        lst.add(nums[y]);
        lst.add(nums[l]);
        lst.add(nums[r]);

        return lst;

    }
    public List<List<Integer>> fourSum(int[] nums, int target) {
        
        Arrays.sort(nums);
        
        List<List<Integer>> res = new ArrayList<>();


        int i = 0;
        for(i = 0; i < nums.length; i++){
            
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }

            for(int j = i + 1; j < nums.length; j++){
                if(j > i + 1 && nums[j] == nums[j - 1]){
                    continue;
                }
                else{

                int left = j + 1;
                int right = nums.length - 1;

                while(left < right){
                    long sum = (long) nums[i] + nums[j] + nums[left] + nums[right];

                    if(sum == target){

                        List<Integer> t = addList(nums, i, j, left, right);
                        res.add(new ArrayList<>(t));
                        

                        left++;
                        right--;

                        while(left < right && nums[left] == nums[left - 1]){
                            left++;
                        } 
                        
                        while(left < right && nums[right] == nums[right + 1]){
                            right--;
                        }


                    }
                    else if(sum < target){
                        left++;
                    }
                    else{
                        right--;
                    }
                }
            }
            }
            
        }

        return res;

    }
}