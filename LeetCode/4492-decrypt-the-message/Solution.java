class Solution {
    public String decryptMessage(String s) {
        String alpha ="abcdefghijklmnopqrstuvwxyz";
        String[] tokens=s.split(" ");
        StringBuilder ans=new StringBuilder();

        for(int i=0; i<tokens.length; i++){
            String[] parts=tokens[i].split("#");
        String word=parts[0];
        int shift = (int) (Long.parseLong(parts[1])%26);

        if(i>0) ans.append(" ");

            for(int j=0; j<word.length(); j++){
                int idx=alpha.indexOf(word.charAt(j))-shift;
                if(idx<0) idx+=26;
                ans.append(alpha.charAt(idx));
            }
    }
        return ans.toString();
    }
}