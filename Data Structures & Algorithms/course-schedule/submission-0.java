class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> adj = new HashMap<>();
        int[] indeg = new int[numCourses];

        for (int[] req : prerequisites) {
            int course = req[0];
            int prereq = req[1];

            adj.computeIfAbsent(prereq, k -> new ArrayList<>())
               .add(course);
            indeg[course]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        for (int course = 0; course < numCourses; course++) {
            if (indeg[course] == 0) {
                q.add(course);
            }
        }

        int completed = 0;

        while (!q.isEmpty()) {
            int currCourse = q.remove();
            completed++;

            for (int course : adj.getOrDefault(
                    currCourse, new LinkedList<>())) {
                indeg[course]--;

                if (indeg[course] == 0) {
                    q.add(course);
                }
            }
        }

        return completed == numCourses;
    }
}