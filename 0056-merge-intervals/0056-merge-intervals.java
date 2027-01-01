import java.util.*;
class Solution {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals , (a,b)->Integer.compare(a[0] , b[0]));
        List <int [] > result = new ArrayList<>();

        for (int [] current : intervals){
            if (result.isEmpty() || current[0] > result.get(result.size()-1)[1]){
                result.add(current);
            }
            else{
                int [] last = result.get(result.size()-1);
                last[1] = Math.max(last[1] , current[1]);
            }
        }

        return result.toArray(new int[result.size()][]);
    }
}