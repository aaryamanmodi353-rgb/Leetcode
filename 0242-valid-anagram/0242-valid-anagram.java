class Solution {
    public boolean isAnagram(String s, String t) {

        int freq[] = new int[26];

        int i = 0;
        for(i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            freq[ch - 'a']++;

        }

        for(i = 0; i < t.length(); i++){
            char ch = t.charAt(i);
            freq[ch - 'a']--;
        }

        

        for(i = 0; i < freq.length; i++){
            if(freq[i] != 0){
                return false;
            }
        }

        return true;
    }
}