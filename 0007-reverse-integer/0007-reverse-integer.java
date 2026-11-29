class Solution {
    public int reverse(int x) {

        int sum = 0;

        int num = x;

        while(num != 0){

            int t = num % 10;
            num /= 10;

            if(sum < Integer.MIN_VALUE / 10 || sum == Integer.MIN_VALUE / 10 && t < -8){
                return 0;
            }

            if(sum > Integer.MAX_VALUE / 10 || sum == Integer.MAX_VALUE / 10 && t > 7){
                return 0;
            }

            sum = sum * 10 + t;
        }

        return sum;
        
    }
}