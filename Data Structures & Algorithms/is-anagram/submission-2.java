class Solution {
    //function for telling whether two strings are anagrams (same amount of same letters)
    // O(n+m) time complexity
    public boolean isAnagram(String s, String t) {
        // if the two strings are different length, return false
        if (s.length() != t.length()){
            return false;
        }
        // string s
        HashMap<Character,Integer>  sMap = new HashMap<Character,Integer>();
        for(char i : s.toCharArray()){
            //if this is a new char
            if(sMap.get(i) == null){
                sMap.put(i,1);
            }
            else{
                sMap.put(i, sMap.get(i) + 1);
            }
        }

        // string t
        HashMap<Character,Integer>  tMap = new HashMap<Character,Integer>();
        for(char i : t.toCharArray()){
            //if this is a new char
            if(tMap.get(i) == null){
                tMap.put(i,1);
            }
            else{
                tMap.put(i, tMap.get(i) + 1);
            }
        }
        // compare hashmaps
        for(char c : sMap.keySet()){
            // if the same character has a different frequence, its a false
            if(!sMap.get(c).equals(tMap.get(c))){
                return false;
            }
        }
    return true;
    }
}
