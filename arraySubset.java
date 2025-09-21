/*Given two arrays a[] and b[], your task is to determine whether b[] is a subset of a[].

Examples:

Input: a[] = [11, 7, 1, 13, 21, 3, 7, 3], b[] = [11, 3, 7, 1, 7]
Output: true
Explanation: b[] is a subset of a[]*/

class Solution {
    public boolean isSubset(int a[], int b[]) {
        Arrays.sort(a);
        Arrays.sort(b);
        if(b.length > a.length)
            return false;
        int i=0, j=0;
        while(i<a.length && j<b.length){
            if(a[i] < b[j]){
                i++;
            }
            else if(a[i] == b[j]){
                i++;
                j++;
            }
            else
                return false;
        }
        return j==b.length;
    }
}
