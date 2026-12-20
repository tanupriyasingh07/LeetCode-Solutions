class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] freq=new int[26];
        for(char c: word.toCharArray()){
            freq[c-'a']++;
        }
        int score=0;
        for(int i=0; i<chars.length(); i++){
            int idx=chars.charAt(i)-'a';
            score+=Math.min(freq[idx], limits[i]);
            freq[idx]=0;
        }
        return score;
    }
}