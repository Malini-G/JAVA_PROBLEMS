/*Given two arrays a[] and b[] of equal size, the task is to find whether the elements in the arrays are equal.
Two arrays are said to be equal if both contain the same set of elements, arrangements (or permutations) of elements may be different though.
Note: If there are repetitions, then counts of repeated elements must also be the same for two arrays to be equal.

Examples:

Input: a[] = [1, 2, 5, 4, 0], b[] = [2, 4, 5, 0, 1]
Output: true
Explanation: Both the array can be rearranged to [0,1,2,4,5]*/


class Solution {
    public static boolean checkEqual(int[] a, int[] b) {
        // code here
        Map<Integer, Integer> hash = new HashMap<Integer, Integer>();
        
        for(int i:a){
            hash.put(i,hash.getOrDefault(i,0)+1);
        }
        
        for(int j:b){
            if(!hash.containsKey(j))
                return false;
            hash.put(j,hash.get(j)-1);
            if(hash.get(j) == 0)
                hash.remove(j);
        }
        return hash.isEmpty();
        
    }
}


        /*Arrays.sort(a);
        Arrays.sort(b);
        if(a.length != b.length)
            return false;
        for(int i=0; i<a.length; i++){
            if(a[i] != b[i])
                return false;
        }
        return true;*/