class Solution {

    public String encode(List<String> strs) {
        String out = new String();

        StringBuilder res = new StringBuilder();

        for(String s: strs){
            res.append(s.length()).append('#').append(s);
        }
        return res.toString();
    }

    public List<String> decode(String str) {

        int idx = 0;

        List<String> ret = new ArrayList<>();

        while(idx < str.length()){
            int j = idx;
            while(str.charAt(j) != '#'){
                j++;
            }
            int length = Integer.parseInt(str.substring(idx, j));
            idx = j + 1;
            j = idx + length;
            ret.add(str.substring(idx , j));
            idx = j;

        }
        return ret;

    }
}
