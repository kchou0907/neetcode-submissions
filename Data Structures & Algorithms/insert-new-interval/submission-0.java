class Solution {
    // [1,2] [3,5] [9,11]
    // new: [6, 10]
    // [1,2] [3,5] [6,11]
    public int[][] insert(int[][] intervals, int[] newInterval) {
        List<int[]> resList = new LinkedList<>();
        
        int i = 0;
        while (i < intervals.length && intervals[i][1] < newInterval[0]) {
            resList.add(intervals[i]);
            i++;
        }

        while (i < intervals.length && newInterval[1] >= intervals[i][0]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        resList.add(newInterval);
         
        while (i < intervals.length) {
            resList.add(intervals[i]);
            i++;
        }

        return resList.toArray(new int[resList.size()][]);
    }
}
