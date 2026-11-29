class Solution {
    public boolean isPalindrome(int x) {

        int nums = x;

        if(x < 0){
            return false;
        }

        int sum = 0;

        while(nums != 0){

            int temp = nums % 10;
            sum =   sum * 10  + temp;
            nums /= 10;

        }

        return sum == x;
        
    }
}