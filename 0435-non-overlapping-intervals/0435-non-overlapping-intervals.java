class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int n=intervals.length;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int c=0;
        int pre=intervals[0][1];
        for(int i=1;i<n;i++){
            if(pre>intervals[i][0]) c++;
            else pre=intervals[i][1];
        }
        return c;
    }
}