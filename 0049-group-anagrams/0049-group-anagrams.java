class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
    if(strs.length == 0){
        return new ArrayList();
    }

    HashMap<String, List> hs1 = new HashMap<>();
    for(String s : strs){
        char ch [] = s.toCharArray();
        Arrays.sort(ch);
        String key = String.valueOf(ch);
        if(!hs1.containsKey(key)){
            hs1.put(key,new ArrayList());
            hs1.get(key).add(s);
        }
        else{
            hs1.get(key).add(s);
        }
    }
    return new ArrayList(hs1.values());


        
    }
        
    }
