class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder a=new StringBuilder();
        for(String i:words){
            a.append(i);
            if(a.toString().equals(s))return true;
        }
        return false;
    }
}