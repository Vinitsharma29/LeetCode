class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        int j = s.length()-1;
        int i=0;
    
        while(i<j){
            if(Character.isLetterOrDigit(s.charAt(i)) && Character.isLetterOrDigit(s.charAt(j))){
                if(s.charAt(i)==s.charAt(j)){
                i++;
                j--;    
            }else{
                return false;
            }
            }else{
                if(!Character.isLetterOrDigit(s.charAt(i))){
                    i++;
                }
                if(!Character.isLetterOrDigit(s.charAt(j))){
                    j--;
                }
            }
        }
        return true;
    }
}