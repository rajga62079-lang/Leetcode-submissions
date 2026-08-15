class Solution {
    public boolean isAnagram(String s, String t) {
        char[] ch1 = s.toCharArray();
        char[] ch2 = t.toCharArray();
        boolean flag = true;
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        if(ch1.length != ch2.length) return false;
        else{
            for(int i = 0 ; i< ch1.length;i++){
            if(ch1[i] != ch2[i]) flag = false;
        }
        }
      
        if(flag)return true;
        else return false;
    }
}
