class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String,List<String>> res = new HashMap();

        for(String s : strs) {

            int[] cnt = new int[26];

            for(int i = 0; i < s.length(); i++){

                char c = s.charAt(i);

                cnt[c - 'a'] += 1;
            }

            
            String key = Arrays.toString(cnt);
            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(s);
        }

        return new ArrayList<>(res.values());
    }
}
