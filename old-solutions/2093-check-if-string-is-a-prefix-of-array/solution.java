class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String joined = String.join("",words);
        if(s.length() > joined.length()) return false;
        for(int i = 0; i < s.length() ; i++){
            if(s.charAt(i) != joined.charAt(i)) return false;
        }
        int len = 0;
        for(String word : words){
            len += word.length();
            if(s.length() == len) return true;
        }
        return false;

    }
}
