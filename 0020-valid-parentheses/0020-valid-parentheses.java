class Solution {
    public boolean isValid(String s) {

        Stack<Character> stk = new Stack<>();

        int i = 0;
        for(i = 0; i < s.length(); i++){
            
            char ch = s.charAt(i);

            if(ch == '(' || ch == '{' || ch == '['){
                stk.push(ch);

            }
            else{

                if(!stk.isEmpty() && ch == ')' && stk.peek() == '('){
                    stk.pop();

                }

             else if(!stk.isEmpty() && ch == '}' && stk.peek() == '{'){
                    stk.pop();
                    
                }

             else if(!stk.isEmpty() && ch == ']' && stk.peek() == '['){
                    stk.pop();
                    
                }

                else{
                    return false;
                }



               

            }

            
        }

        return stk.isEmpty();
        
    }
}