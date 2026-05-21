class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        char[] sa = s.toCharArray();
        char[] ta = t.toCharArray();
        int[] freq = new int[26];

        for(int i = 0;i<sa.length;i++){
            freq[sa[i]-'a']++;
            freq[ta[i]-'a']--;
        }

        for(int num: freq){
            if(num !=0)
                return false;
        }

    return true;        

    }
}
