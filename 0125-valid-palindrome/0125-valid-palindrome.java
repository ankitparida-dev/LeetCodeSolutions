class Solution {
    public String reverse(String s){
        StringBuilder sb=new StringBuilder(s);
        return sb.reverse().toString();
    }
    public boolean isPalindrome(String s) {
       String str=s.toLowerCase().replaceAll("[^a-z0-9]","");
       return str.equals(reverse(str));
    }
}