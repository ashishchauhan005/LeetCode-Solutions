class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        char[] word=s.toCharArray();
        for(int i=1;i<n;i=i+2){
            if(Character.isDigit(word[i])){
                word[i]=(char) (word[i-1]+word[i]-'0');
            }
        }
        return new String(word);
    }
}