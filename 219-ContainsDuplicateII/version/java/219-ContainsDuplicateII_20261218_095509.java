// Last updated: 18/12/2026, 09:55:09
1class Solution {
2    public boolean containsNearbyDuplicate(int[] num, int k) {
3        HashSet<Integer>set=new HashSet<>();
4        for(int i=0;i<num.length;i++){
5            if(set.contains(num[i])){
6                return true;
7            }
8            set.add(num[i]);
9            if(set.size()>k){
10                set.remove(num[i-k]);
11            }
12        } 
13        return false; 
14    }
15}