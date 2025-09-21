/*Given a positive integer, n. Find the factorial of n.

Examples :

Input: n = 5
Output: 120
Explanation: 1 x 2 x 3 x 4 x 5 = 120*/

class Solution {
    // Function to calculate factorial of a number.
    int factorial(int n) {
        // code here
        if(n==1 || n==0)
            return 1;
        else
            return n*factorial(n-1);
    }
}