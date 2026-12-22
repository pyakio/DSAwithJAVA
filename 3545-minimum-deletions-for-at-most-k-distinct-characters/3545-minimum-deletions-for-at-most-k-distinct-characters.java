class Solution {
    public int minDeletion(String s, int k) {
        int [] freq = new int[26];
        int del = 0;
        for( char c : s.toCharArray()) {
            freq[c-'a']++;
        }
        Arrays.sort(freq);
        for(int i = 0; i < 26 - k; i++){
            del += freq[i];
        }
        return del;
    }
}