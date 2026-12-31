class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {


    if(strs.length == 0){
        return new ArrayList<>();
    }

    HashMap<String, List> hmap = new HashMap<>();


    for(String str : strs){

        char ch[] = str.toCharArray();
        Arrays.sort(ch);
        String strnew = String.valueOf(ch);

        if(!hmap.containsKey(strnew)){
            hmap.put(strnew, new ArrayList<>());
            hmap.get(strnew).add(str);
        }
        else{
            hmap.get(strnew).add(str);
        }
    }

    return new ArrayList(hmap.values());
    


        
    }
        
    }
