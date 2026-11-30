class Solution {
    

    public int romanToInt(String s) {
        Map<String,Integer> hs = new HashMap<>();

        {
            hs.put("I",1);
            hs.put("V",5);
            hs.put("X",10);
            hs.put("D",500);
            hs.put("IV",4);
            hs.put("IX",9);
            hs.put("XL",40);
            hs.put("L",50);
            hs.put("XC",90);
            hs.put("C",100);
            hs.put("CD",400);
            hs.put("CM",900);
            hs.put("M",1000);
        }
        
            

   int sum = 0;
   int i = 0;
   while(i < s.length()){
    if(i < s.length()-1){
        String symbol = s.substring(i, i+2);
        
        if(hs.containsKey(symbol)){
            sum += hs.get(symbol);
            i += 2;
            continue;
        }
    }
    String symbols = s.substring(i,i+1);
    sum += hs.get(symbols);
    i += 1;
    
   }
   return sum;
        
    }
      
        
    
    
}