class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;
        
        while (left < right){
            char cleft = s.charAt(left);
            char cright = s.charAt(right);
            if(!Character.isLetterOrDigit(cleft)){
                left++;
                continue;
            }
            if(!Character.isLetterOrDigit(cright)){
                right--;
                continue;

            }
            if(Character.toLowerCase(cleft) == Character.toLowerCase(cright)){
                left++;right--;
            }
            else return false;
        }
        return true;
    }
}
