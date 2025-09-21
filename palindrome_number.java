/*Given an integer x, return true if x is a palindrome, and false otherwise.
Example 1:

Input: x = 121
Output: true
Explanation: 121 reads as 121 from left to right and from right to left.*/


class Solution {
    public boolean isPalindrome(int x) {
        String s = Integer.toString(x);
        int i=0, j=s.length()-1;

        while(i<j){
            if(s.charAt(i) != s.charAt(j))
                return false;
            i++;
            j--;
        }
        return true;
    }
}