/*You are given a number n. You need to find the count of digits in n.

Examples :

Input: n = 1
Output: 1
Explanation: Number of digit in 1 is 1.*/

class Solution {
    public static int countDigits(int n) {
        // Code here
        int c =0;
        while(n != 0){
            int mod = n%10;
            c++;
            n = n/10;
        }
        return c;
    }
}