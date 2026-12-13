class Solution {
   
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i = 0 ;i < s.length(); i++){
           if (s.charAt(i) < 'a' || s.charAt(i) > 'z'){
                     char t =  s.charAt(i-1);
                    int n =s.charAt(i) - '0';
                    sb.setCharAt(i,(char)(t+n));

            }
        }
        return sb.toString();
    }
}