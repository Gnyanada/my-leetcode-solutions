class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] seen=new boolean[26];
        for(char c:sentence.toCharArray()) {
            seen[c-'a']=true;
        }
        for(int i=0;i<26;i++) {
            if(!seen[i]) {
                return false;
            }
        }
        return true;
    }
}