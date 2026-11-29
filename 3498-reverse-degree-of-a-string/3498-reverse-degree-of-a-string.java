class Solution {
    public int reverseDegree(String s) {

        int sum = 0;

        int i = 0;
        for(i = 0; i < s.length(); i++){

            int temp =  'z' - s.charAt(i) + 1;
            int product = temp * (i + 1);


            sum  += product;
            
        }

        return sum;
        
    }
}