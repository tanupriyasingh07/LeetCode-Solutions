class Solution {
    public long findPermutationDifference(String s, String t) {
        long diff=0;
        int n=s.length();
        for(char c='a'; c<='z'; c++){
            int i=0,j=0;
            while(i<n && j<n){
                while(i<n && s.charAt(i) != c) i++;
                while(j<n && t.charAt(j) != c) j++;
                if(i<n && j<n) diff += Math.abs(i++ - j++);
            }
        }
        return diff;
    }
}